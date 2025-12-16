-- Создание таблицы PERSONS согласно заданию
-- Первичный ключ: сочетание name, surname, age
CREATE TABLE IF NOT EXISTS PERSONS (
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    age INT NOT NULL,
    phone_number VARCHAR(20),
    city_of_living VARCHAR(100) NOT NULL,

    PRIMARY KEY (name, surname, age)
);