CREATE TABLE flipkart_users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(255) NOT NULL
);

insert into flipkart_users (user_name) values ('Alice');
insert into flipkart_users (user_name) values ('Bob');
insert into flipkart_users (user_name) values ('Charlie');
insert into flipkart_users (user_name) values ('David');
insert into flipkart_users (user_name) values ('Eve');
insert into flipkart_users (user_name) values ('Frank');
insert into flipkart_users (user_name) values ('Grace');


create table flipkart_products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(255) NOT NULL,
    product_category VARCHAR(255) NOT NULL,
    current_price DECIMAL(10, 2) NOT NULL
);

insert into flipkart_products (product_name, product_category, current_price) values ('iPhone 13', 'Electronics', 999.99);
insert into flipkart_products (product_name, product_category, current_price) values ('study table', 'Furniture', 349.99);
insert into flipkart_products (product_name, product_category, current_price) values ('Atomberg Fan', 'Electrical', 1199);
insert into flipkart_products (product_name, product_category, current_price) values ('Nike Shoes', 'Footwear', 149.99);
insert into flipkart_products (product_name, product_category, current_price) values ('Lego Set', 'Toys', 59.99);
insert into flipkart_products (product_name, product_category, current_price) values ('Samsung TV', 'Electronics', 499.99);
insert into flipkart_products (product_name, product_category, current_price) values ('Dining Table', 'Furniture', 899.99);
insert into flipkart_products (product_name, product_category, current_price) values ('Philips Trimmer', 'Electronics', 199.99);

create table flipkart_orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    product_id INT,
    order_status VARCHAR(50) NOT NULL,
    eta_delivery_date DATE,
    order_date DATE,
    bill_amount DECIMAL(10, 2) NOT NULL,

    FOREIGN KEY (user_id) REFERENCES flipkart_users(user_id),
    FOREIGN KEY (product_id) REFERENCES flipkart_products(product_id)
);

insert into flipkart_orders (user_id, product_id, order_status, eta_delivery_date, order_date, bill_amount) values (1, 1, 'Delivered', '2026-04-17', '2026-04-11', 999.99);
insert into flipkart_orders (user_id, product_id, order_status, eta_delivery_date, order_date, bill_amount) values (1, 2, 'Delivered', '2026-04-19', '2026-04-11', 349.99);
insert into flipkart_orders (user_id, product_id, order_status, eta_delivery_date, order_date, bill_amount) values (1, 3, 'Processing', '2026-04-27', '2026-04-11', 1199);
insert into flipkart_orders (user_id, product_id, order_status, eta_delivery_date, order_date, bill_amount) values (1, 4, 'Delivered', '2026-04-17', '2026-04-11', 149.99);
insert into flipkart_orders (user_id, product_id, order_status, eta_delivery_date, order_date, bill_amount) values (2, 5, 'Shipped', '2026-04-21', '2026-04-11', 59.99);
insert into flipkart_orders (user_id, product_id, order_status, eta_delivery_date, order_date, bill_amount) values (2, 6, 'Processing', '2026-04-28', '2026-04-11', 499.99);


commit;