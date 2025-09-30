CREATE TABLE book (
    id bigint auto_increment primary key,
    name varchar(255) not null,
    price decimal(10,2) not null,
    status varchar(255) not null unique,
    customer_id bigint not null,
    FOREIGN KEY (customer_id) REFERENCES customer(id)
);
