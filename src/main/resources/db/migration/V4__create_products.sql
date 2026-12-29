CREATE SEQUENCE IF NOT EXISTS seq_product START WITH 1 INCREMENT BY 1;

CREATE TABLE products
(
    id                BIGINT         NOT NULL,
    created_at        TIMESTAMP WITHOUT TIME ZONE,
    updated_at        TIMESTAMP WITHOUT TIME ZONE,
    name              VARCHAR(150)   NOT NULL,
    description       VARCHAR(500),
    price             DECIMAL(10, 2) NOT NULL,
    status            VARCHAR(255)   NOT NULL,
    prep_time_minutes INTEGER        NOT NULL,
    image             VARCHAR(255),
    category_id       BIGINT         NOT NULL,
    CONSTRAINT pk_products PRIMARY KEY (id)
);

ALTER TABLE products
    ADD CONSTRAINT FK_PRODUCTS_ON_CATEGORY FOREIGN KEY (category_id) REFERENCES categories (id);