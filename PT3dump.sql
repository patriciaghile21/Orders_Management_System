--
-- PostgreSQL database dump
--

-- Dumped from database version 17.5
-- Dumped by pg_dump version 17.5

-- Started on 2025-05-22 20:21:51

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 218 (class 1259 OID 18346)
-- Name: clients; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.clients (
    client_id integer NOT NULL,
    name character varying(50) NOT NULL,
    email character varying(100) NOT NULL,
    age integer,
    address character varying(200)
);


ALTER TABLE public.clients OWNER TO postgres;

--
-- TOC entry 217 (class 1259 OID 18345)
-- Name: clients_client_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.clients_client_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.clients_client_id_seq OWNER TO postgres;

--
-- TOC entry 4874 (class 0 OID 0)
-- Dependencies: 217
-- Name: clients_client_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.clients_client_id_seq OWNED BY public.clients.client_id;


--
-- TOC entry 222 (class 1259 OID 18362)
-- Name: orders; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.orders (
    order_id integer NOT NULL,
    client_id integer NOT NULL,
    product_id integer NOT NULL,
    quantity integer NOT NULL
);


ALTER TABLE public.orders OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 18361)
-- Name: orders_order_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.orders_order_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.orders_order_id_seq OWNER TO postgres;

--
-- TOC entry 4875 (class 0 OID 0)
-- Dependencies: 221
-- Name: orders_order_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.orders_order_id_seq OWNED BY public.orders.order_id;


--
-- TOC entry 220 (class 1259 OID 18355)
-- Name: products; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.products (
    product_id integer NOT NULL,
    product_name character varying(100) NOT NULL,
    price numeric(10,2) NOT NULL,
    stock_quantity integer NOT NULL
);


ALTER TABLE public.products OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 18354)
-- Name: products_product_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.products_product_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.products_product_id_seq OWNER TO postgres;

--
-- TOC entry 4876 (class 0 OID 0)
-- Dependencies: 219
-- Name: products_product_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.products_product_id_seq OWNED BY public.products.product_id;


--
-- TOC entry 4705 (class 2604 OID 18349)
-- Name: clients client_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.clients ALTER COLUMN client_id SET DEFAULT nextval('public.clients_client_id_seq'::regclass);


--
-- TOC entry 4707 (class 2604 OID 18365)
-- Name: orders order_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.orders ALTER COLUMN order_id SET DEFAULT nextval('public.orders_order_id_seq'::regclass);


--
-- TOC entry 4706 (class 2604 OID 18358)
-- Name: products product_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products ALTER COLUMN product_id SET DEFAULT nextval('public.products_product_id_seq'::regclass);


--
-- TOC entry 4864 (class 0 OID 18346)
-- Dependencies: 218
-- Data for Name: clients; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.clients (client_id, name, email, age, address) VALUES (3, 'Alice Johnson', 'alicej@example.com', 28, '789 Pine St, Capital City');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (5, 'Charlie Davis', 'charlied@example.com', 40, '202 Birch St, Shelbyville');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (6, 'Eve Miller', 'evemiller@example.com', 22, '303 Cedar St, Capital City');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (7, 'Frank Wilson', 'frankw@example.com', 45, '404 Fir St, Springfield');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (8, 'Grace Moore', 'gracemoore@example.com', 32, '505 Redwood St, Shelbyville');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (9, 'Henry Taylor', 'henryt@example.com', 50, '606 Cedar St, Capital City');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (12, 'Maria', 'maria@gmai.com', 24, '57, Str Bucuresti');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (13, 'Miruna', 'miruna@gmail.com', 23, 'Fabricii, nr 7');
INSERT INTO public.clients (client_id, name, email, age, address) VALUES (14, 'Patricia', 'patriciaghile21@gmail.com', 21, 'Fabricii, nr 12');


--
-- TOC entry 4868 (class 0 OID 18362)
-- Dependencies: 222
-- Data for Name: orders; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (3, 3, 3, 3);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (5, 5, 5, 1);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (6, 6, 6, 2);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (8, 8, 8, 4);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (14, 3, 8, 3);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (15, 9, 5, 9);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (16, 9, 4, 2);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (18, 3, 1, 6);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (19, 3, 2, 50);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (20, 5, 5, 15);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (22, 3, 13, 3);
INSERT INTO public.orders (order_id, client_id, product_id, quantity) VALUES (23, 6, 4, 3);


--
-- TOC entry 4866 (class 0 OID 18355)
-- Dependencies: 220
-- Data for Name: products; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (3, 'Tablet', 299.99, 30);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (6, 'TV', 799.99, 40);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (8, 'Keyboard', 89.99, 77);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (2, 'Smartphone', 499.99, 50);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (5, 'Smartwatch', 199.99, 126);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (14, 'mouse', 15.00, 4);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (15, 'geanta UTCN', 20.00, 35);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (1, 'laptop', 899.00, 38);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (13, 'PC', 777.00, 37);
INSERT INTO public.products (product_id, product_name, price, stock_quantity) VALUES (4, 'Headphones', 149.99, 195);


--
-- TOC entry 4877 (class 0 OID 0)
-- Dependencies: 217
-- Name: clients_client_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.clients_client_id_seq', 14, true);


--
-- TOC entry 4878 (class 0 OID 0)
-- Dependencies: 221
-- Name: orders_order_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.orders_order_id_seq', 23, true);


--
-- TOC entry 4879 (class 0 OID 0)
-- Dependencies: 219
-- Name: products_product_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.products_product_id_seq', 15, true);


--
-- TOC entry 4709 (class 2606 OID 18353)
-- Name: clients clients_email_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.clients
    ADD CONSTRAINT clients_email_key UNIQUE (email);


--
-- TOC entry 4711 (class 2606 OID 18351)
-- Name: clients clients_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.clients
    ADD CONSTRAINT clients_pkey PRIMARY KEY (client_id);


--
-- TOC entry 4715 (class 2606 OID 18367)
-- Name: orders orders_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.orders
    ADD CONSTRAINT orders_pkey PRIMARY KEY (order_id);


--
-- TOC entry 4713 (class 2606 OID 18360)
-- Name: products products_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products
    ADD CONSTRAINT products_pkey PRIMARY KEY (product_id);


--
-- TOC entry 4716 (class 2606 OID 18368)
-- Name: orders orders_client_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.orders
    ADD CONSTRAINT orders_client_id_fkey FOREIGN KEY (client_id) REFERENCES public.clients(client_id) ON DELETE CASCADE;


--
-- TOC entry 4717 (class 2606 OID 18373)
-- Name: orders orders_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.orders
    ADD CONSTRAINT orders_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.products(product_id) ON DELETE CASCADE;


-- Completed on 2025-05-22 20:21:52

--
-- PostgreSQL database dump complete
--

