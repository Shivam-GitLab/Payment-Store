# DELETE FROM flyway_schema_history WHERE version = '6';

-- Create categories table first
CREATE TABLE categories (
                            id TINYINT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(255) NOT NULL
);

-- Then create products table
CREATE TABLE products (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          price DECIMAL(10, 2) NOT NULL,
                          category_id TINYINT,
                          CONSTRAINT fk_category
                              FOREIGN KEY (category_id) REFERENCES categories(id)
                                  ON DELETE RESTRICT
);
