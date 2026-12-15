CREATE TABLE users (
                       user_id SERIAL PRIMARY KEY,
                       email VARCHAR(50),
                       first_name VARCHAR(50),
                       last_name VARCHAR(50)
);

INSERT INTO users (email, first_name, last_name)
VALUES
    ('jsmith@gmail.com', 'John', 'Smith'),
    ('andi@murach.com', 'Andrea', 'Steelman'),
    ('joelmurach@yahoo.com', 'Joel', 'Murach');