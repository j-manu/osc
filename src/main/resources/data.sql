INSERT INTO orders (id, customer_name, customer_email, created_at) VALUES (1, 'Alice Johnson', 'alice@example.com', '2025-03-01T10:00:00');
INSERT INTO orders (id, customer_name, customer_email, created_at) VALUES (2, 'Bob Smith', 'bob@example.com', '2025-03-05T14:30:00');

INSERT INTO order_items (id, product_code, product_name, quantity, unit_price, order_id) VALUES (1, 'LAPTOP-001', 'Business Laptop 15"', 2, 999.99, 1);
INSERT INTO order_items (id, product_code, product_name, quantity, unit_price, order_id) VALUES (2, 'MOUSE-042', 'Wireless Mouse', 2, 29.99, 1);
INSERT INTO order_items (id, product_code, product_name, quantity, unit_price, order_id) VALUES (3, 'KBD-007', 'Mechanical Keyboard', 1, 149.99, 2);
