package org.example.tema3.businesslogic;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.lang.reflect.Field;
import java.util.List;

/**
 * A Utility class that uses reflection to populate a JavaFX TableView
 *  with columns based on the fields of the given data objects.
 */

public class ReflectionUtility {

    /**
     * Generates columns for a TableView using reflection and fills it with the given data list.
     */
    public static <T> void populateTableWithReflection(TableView<T> tableView, List<T> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return;
        }

        tableView.getColumns().clear();
        tableView.getItems().clear();

        Class<?> clazz = dataList.get(0).getClass();

        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            String fieldName = field.getName();

            TableColumn<T, Object> column = new TableColumn<>(capitalize(fieldName));
            column.setCellValueFactory(new PropertyValueFactory<>(fieldName));

            tableView.getColumns().add(column);
        }

        tableView.setItems(FXCollections.observableArrayList(dataList));
    }

    /**
     * Capitalizes the first letter of the given string (used for column headers).
     */
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
