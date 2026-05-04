-- Categorías
insert into category (id, name, description) values
(nextval('category_seq'), 'Electrónica', 'Dispositivos electrónicos'),
(nextval('category_seq'), 'Ropa', 'Prendas de vestir'),
(nextval('category_seq'), 'Alimentos', 'Productos comestibles'),
(nextval('category_seq'), 'Hogar', 'Artículos para el hogar'),
(nextval('category_seq'), 'Deportes', 'Equipo deportivo');

-- Productos (usando subqueries para evitar errores de FK)
insert into product (id, name, description, available_quantity, price, category_id) values
(nextval('product_seq'), 'Laptop', 'Laptop gamer', 10, 15000.00, (select id from category where name = 'Electrónica' limit 1)),
(nextval('product_seq'), 'Audífonos', 'Audífonos inalámbricos', 25, 800.00, (select id from category where name = 'Electrónica' limit 1)),
(nextval('product_seq'), 'Playera', 'Playera de algodón', 50, 200.00, (select id from category where name = 'Ropa' limit 1)),
(nextval('product_seq'), 'Sofá', 'Sofá de 3 plazas', 5, 7000.00, (select id from category where name = 'Hogar' limit 1)),
(nextval('product_seq'), 'Balón', 'Balón de fútbol', 30, 300.00, (select id from category where name = 'Deportes' limit 1));