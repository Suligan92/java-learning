-- Mini-magazin: schema, date de test si interogari
-- Rulare (din radacina proiectului): psql java_learning -f sql/magazin.sql

-- Stergem tabelele vechi, daca exista (ordinea conteaza!)
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE
);

CREATE TABLE products (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name TEXT NOT NULL,
    price NUMERIC(10, 2) NOT NULL CHECK (price > 0)
);

CREATE TABLE orders (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    customer_id INTEGER NOT NULL REFERENCES customers(id),
    created_at DATE NOT NULL DEFAULT CURRENT_DATE
);

CREATE TABLE order_items (
    order_id INTEGER NOT NULL REFERENCES orders(id),
    product_id INTEGER NOT NULL REFERENCES products(id),
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    PRIMARY KEY (order_id, product_id)
);

-- Date de test
INSERT INTO customers (name, email) VALUES ('Ana', 'ana@mail.com'), ('Ion', 'ion@mail.com');
INSERT INTO products (name, price) VALUES ('Pere', 12.50), ('Mere', 8.00), ('Banane', 15.75);
INSERT INTO orders (customer_id) VALUES (1), (1), (2);
INSERT INTO order_items (order_id, product_id, quantity)
VALUES (1, 1, 2), (1, 2, 1), (2, 3, 3), (3, 1, 1), (3, 3, 2);

-- Total pe comanda
SELECT order_items.order_id,
       SUM(order_items.quantity * products.price) AS total_comanda
FROM order_items
JOIN products ON order_items.product_id = products.id
GROUP BY order_items.order_id
ORDER BY order_items.order_id;

-- Cat a cheltuit fiecare client
SELECT customers.name,
       SUM(order_items.quantity * products.price) AS total_cheltuit
FROM customers
JOIN orders ON orders.customer_id = customers.id
JOIN order_items ON order_items.order_id = orders.id
JOIN products ON order_items.product_id = products.id
GROUP BY customers.id, customers.name
ORDER BY customers.id;