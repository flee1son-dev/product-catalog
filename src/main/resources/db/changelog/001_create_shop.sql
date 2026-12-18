--liquibase formatted sql

--changeset student:001-create-shop
create table products (
    id bigserial primary key,
    product_name varchar(255) not null,
    sku varchar(255) unique,
    category varchar(255),
    price numeric(12, 2),
    stock_quantity integer,
    created_at timestamp
);

create table users (
    id bigserial primary key,
    name varchar(255) not null,
    age integer
);

create table orders (
    id bigserial primary key,
    user_id bigint references users(id),
    order_date timestamp,
    status varchar(255)
);

create table order_items (
     id bigserial primary key,
     order_id bigint references orders(id),
     product_id bigint references products(id),
     quantity integer,
     unit_price numeric(12, 2)
);