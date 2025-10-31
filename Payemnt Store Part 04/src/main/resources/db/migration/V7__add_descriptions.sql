# DELETE FROM flyway_schema_history WHERE version = '7';
ALTER TABLE products
    ADD `description` TEXT NULL;
ALTER TABLE products
    MODIFY `description` TEXT NOT NULL;

