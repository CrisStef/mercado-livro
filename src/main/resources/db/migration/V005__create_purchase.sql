CREATE TABLE purchase (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT,
    nfe VARCHAR(255),
    price DECIMAL(19,2) NOT NULL,
    created_at DATETIME NOT NULL,
    CONSTRAINT fk_purchase_customer FOREIGN KEY (customer_id)
        REFERENCES customer (id)
);

CREATE TABLE purchase_book (
    purchase_id BIGINT NOT NULL,
    book_id BIGINT NOT NULL,
    PRIMARY KEY (purchase_id, book_id),
    FOREIGN KEY (purchase_id) REFERENCES purchase(id),
    FOREIGN KEY (book_id) REFERENCES book(id)
);
