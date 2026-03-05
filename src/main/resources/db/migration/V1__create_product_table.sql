CREATE TABLE product (
                         id VARCHAR2(36) PRIMARY KEY,
                         name VARCHAR2(100) NOT NULL,
                         price NUMBER(10, 2) NOT NULL
);

CREATE TABLE raw_material (
                              id VARCHAR2(36) PRIMARY KEY,
                              name VARCHAR2(100) NOT NULL,
                              stock_quantity NUMBER(10, 2) NOT NULL
);

CREATE TABLE product_raw_material (
                                      id VARCHAR2(36) PRIMARY KEY,
                                      product_id VARCHAR2(36) NOT NULL,
                                      raw_material_id VARCHAR2(36) NOT NULL,
                                      quantity_required NUMBER(10, 2) NOT NULL,
                                      CONSTRAINT fk_product FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE,
                                      CONSTRAINT fk_raw_material FOREIGN KEY (raw_material_id) REFERENCES raw_material(id) ON DELETE CASCADE
);