package org.example.tema3.dataaccess;

import org.example.tema3.connection.ConnectionFactory;
import javafx.beans.property.StringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.DoubleProperty;

import java.lang.reflect.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Generic DAO (Data Access Object) with CRUD operations using reflection to map
 *  database records to objects for any entity type.
 * Methods: insert, delete, update, findById, findAll.
 * Designed to work also with JavaFX properties.
 * Shows errors and warnings during database access and reflection operations.
 */
public class AbstractDAO<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());
    private final Class<T> type;

    /**
     * Initializes the DAO by determining the actual type of T using reflection.
     */
    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Converts camelCase strings to snake_case.
     */
    private String camelToSnake(String str) {
        return str.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }

    /**
     * Builds a basic SELECT SQL query using the given field name.
     */
    private String createSelectQuery(String field) {
        return "SELECT * FROM " + type.getSimpleName().toLowerCase() + "s WHERE " + field + " = ?";
    }

    /**
     * Retrieves all records from the corresponding table and maps them to objects.
     */
    public List<T> findAll() {
        List<T> list = new ArrayList<>();
        String query = "SELECT * FROM " + type.getSimpleName().toLowerCase() + "s";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            list = createObjects(resultSet);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findAll " + e.getMessage());
        }

        return list;
    }

    /**
     * Retrieves a single object from the table by its primary key ID.
     */
    public T findById(int id) {
        String query = createSelectQuery(getPrimaryKeyName());

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            List<T> results = createObjects(resultSet);   
            return results.isEmpty() ? null : results.get(0);

        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findById " + e.getMessage());
        }

        return null;
    }

    /**
     * Inserts a new object into the database using its fields, and sets the generated ID.
     */
    public T insert(T t) {
        StringBuilder fields = new StringBuilder();
        StringBuilder values = new StringBuilder();

        try (Connection connection = ConnectionFactory.getConnection()) {
            Field[] fieldsArray = type.getDeclaredFields();

            Arrays.stream(fieldsArray)
                    .map(Field::getName)
                    .map(this::camelToSnake)
                    .filter(columnName -> !columnName.equalsIgnoreCase(getPrimaryKeyName()))
                    .forEach(columnName -> {
                        fields.append(columnName).append(",");
                        values.append("?,");
                    });

            fields.deleteCharAt(fields.length() - 1);
            values.deleteCharAt(values.length() - 1);

            String query = "INSERT INTO " + type.getSimpleName().toLowerCase() + "s (" + fields + ") VALUES (" + values + ")";
            PreparedStatement stmt = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            int paramIndex = 1;
            for (Field field : fieldsArray) {
                String columnName = camelToSnake(field.getName());
                if (columnName.equalsIgnoreCase(getPrimaryKeyName())) continue;

                String getterName = "get" + capitalize(field.getName());
                Method getter = type.getMethod(getterName);
                Object value = getter.invoke(t);

                stmt.setObject(paramIndex++, value);
            }

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                String setterName = "set" + capitalize(snakeToCamel(getPrimaryKeyName()));
                Method setter = type.getMethod(setterName, int.class);
                setter.invoke(t, id);
            }

        } catch (SQLException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            LOGGER.log(Level.SEVERE, "DAO:insert " + e.getMessage(), e);
        }

        return t;
    }

    /**
     * Updates an existing object in the database using its fields, matched by ID.
     */
    public T update(T t) {
        StringBuilder setClause = new StringBuilder();
        Field[] fieldsArray = type.getDeclaredFields();

        try (Connection connection = ConnectionFactory.getConnection()) {
            Arrays.stream(fieldsArray)
                    .map(Field::getName)
                    .map(this::camelToSnake)
                    .filter(columnName -> !columnName.equalsIgnoreCase(getPrimaryKeyName()))
                    .forEach(columnName -> setClause.append(columnName).append(" = ?,"));

            setClause.deleteCharAt(setClause.length() - 1);

            String query = "UPDATE " + type.getSimpleName().toLowerCase() + "s SET " + setClause + " WHERE " + getPrimaryKeyName() + " = ?";
            PreparedStatement stmt = connection.prepareStatement(query);

            int paramIndex = 1;
            for (Field field : fieldsArray) {
                String columnName = camelToSnake(field.getName());
                if (columnName.equalsIgnoreCase(getPrimaryKeyName())) continue;

                String getterName = "get" + capitalize(field.getName());
                Method getter = type.getMethod(getterName);
                Object value = getter.invoke(t);

                stmt.setObject(paramIndex++, value);
            }

            String idGetterName = "get" + capitalize(snakeToCamel(getPrimaryKeyName()));
            Method idGetter = type.getMethod(idGetterName);
            Object idValue = idGetter.invoke(t);
            stmt.setObject(paramIndex, idValue);

            stmt.executeUpdate();

        } catch (SQLException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            LOGGER.log(Level.SEVERE, "DAO:update " + e.getMessage(), e);
        }

        return t;
    }

    /**
     * Deletes an object from the database using its ID.
     */
    public void delete(T t) {
        try (Connection connection = ConnectionFactory.getConnection()) {
            String query = "DELETE FROM " + type.getSimpleName().toLowerCase() + "s WHERE " + getPrimaryKeyName() + " = ?";
            PreparedStatement stmt = connection.prepareStatement(query);

            String idGetterName = "get" + capitalize(snakeToCamel(getPrimaryKeyName()));
            Method idGetter = type.getMethod(idGetterName);
            Object idValue = idGetter.invoke(t);

            stmt.setObject(1, idValue);

            stmt.executeUpdate();

        } catch (SQLException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            LOGGER.log(Level.SEVERE, "DAO:delete " + e.getMessage(), e);
        }
    }

    /**
     * Returns the assumed primary key name based on the class name.
     */
    private String getPrimaryKeyName() {
        return type.getSimpleName().toLowerCase() + "_id";
    }

    /**
     * Converts snake_case strings to camelCase.
     */
    private String snakeToCamel(String snake) {
        StringBuilder result = new StringBuilder();
        boolean nextUpper = false;
        for (char c : snake.toCharArray()) {
            if (c == '_') {
                nextUpper = true;
            } else {
                if (nextUpper) {
                    result.append(Character.toUpperCase(c));
                    nextUpper = false;
                } else {
                    result.append(c);
                }
            }
        }
        return result.toString();
    }

    /**
     * Capitalizes the first letter of a string.
     */
    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    /**
     * Converts a ResultSet into a list of objects of type T using reflection, compatible with JavaFX properties.
     */
    private List<T> createObjects(ResultSet resultSet) {
        List<T> list = new ArrayList<>();
        Constructor<?> ctor;

        try {
            ctor = type.getDeclaredConstructor();
        } catch (NoSuchMethodException e) {
            LOGGER.log(Level.SEVERE, "DAO:createObjects No default constructor", e);
            return list;
        }

        try {
            while (resultSet.next()) {
                ctor.setAccessible(true);
                T instance = (T) ctor.newInstance();

                Arrays.stream(type.getDeclaredFields()).forEach(field -> {
                    String columnName = camelToSnake(field.getName());
                    Object value;
                    try {
                        value = resultSet.getObject(columnName);
                    } catch (SQLException e) {
                        LOGGER.log(Level.WARNING, "Column not found: " + columnName, e);
                        return;
                    }

                    String propertyMethodName = field.getName() + "Property";

                    try {
                        Method propertyMethod = type.getMethod(propertyMethodName);
                        Object propertyObject = propertyMethod.invoke(instance);

                        if (propertyObject instanceof StringProperty) {
                            ((StringProperty) propertyObject).set(value != null ? value.toString() : null);
                        } else if (propertyObject instanceof IntegerProperty) {
                            ((IntegerProperty) propertyObject).set(value != null ? ((Number) value).intValue() : 0);
                        } else if (propertyObject instanceof DoubleProperty) {
                            ((DoubleProperty) propertyObject).set(value != null ? ((Number) value).doubleValue() : 0.0);
                        } else {
                            LOGGER.warning("Unknown property type: " + propertyObject.getClass());
                        }
                    } catch (NoSuchMethodException e) {
                        try {
                            String setterName = "set" + capitalize(field.getName());
                            Method setter = type.getMethod(setterName, field.getType());
                            setter.invoke(instance, value);
                        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {
                            try {
                                field.setAccessible(true);
                                field.set(instance, value);
                            } catch (IllegalAccessException illegalAccessException) {
                                LOGGER.log(Level.SEVERE, "Cannot set field " + field.getName(), illegalAccessException);
                            }
                        }
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        LOGGER.log(Level.SEVERE, "Error invoking property method for " + field.getName(), e);
                    }
                });

                list.add(instance);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "DAO:createObjects " + e.getMessage(), e);
        }

        return list;
    }
}
