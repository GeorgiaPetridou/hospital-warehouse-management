-- 1. Create Drug Category Table
CREATE TABLE drug_categories (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code TEXT NOT NULL UNIQUE,
    name TEXT NOT NULL,
    description TEXT
);

-- 2. Create Drug Table. 'category_id' is a foreign key to 'drug_categories'
CREATE TABLE drugs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code TEXT NOT NULL UNIQUE,
    name TEXT NOT NULL,
    price REAL NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0,
    category_id INTEGER NOT NULL,
    FOREIGN KEY (category_id) REFERENCES drug_categories(id)
);

-- 3. Create Warehouse Movements Table. 'drug_id' is a foreign key to 'drugs'
CREATE TABLE warehouse_movements (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    movement_type TEXT NOT NULL CHECK(movement_type IN ('IMPORT', 'EXPORT')),
    quantity INTEGER NOT NULL,
    movement_date TEXT NOT NULL, -- SQLite uses TEXT for dates
    drug_id INTEGER NOT NULL,
    FOREIGN KEY (drug_id) REFERENCES drugs(id)
);

-- Insert sample categories
INSERT INTO drug_categories (code, name, description)
VALUES ('ANTIB', 'Antibiotics', 'Drugs that fight bacterial infections.'),
('ASP01', 'Aspirins', 'Drugs for headaches.');

-- Insert sample drugs that belongs to those categories
INSERT INTO drugs (code, name, price, stock, category_id)
VALUES ('AMOX250', 'Amoxicillin 250mg', 15.99, 100, 1),
('DEPON250', 'Depon 250mg', 10.99, 50, 2);

-- Insert two sample movements
INSERT INTO warehouse_movements (movement_type, quantity, movement_date, drug_id)
VALUES ('IMPORT', 50, '2023-11-20', 1),
('EXPORT', 20, '2023-11-24', 2);

-- Select all data to see the results
SELECT * FROM drug_categories;
SELECT * FROM drugs;
SELECT * FROM warehouse_movements;