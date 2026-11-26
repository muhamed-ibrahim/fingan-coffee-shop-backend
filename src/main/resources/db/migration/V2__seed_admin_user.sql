INSERT INTO users (id, name, email,phone, password, is_active, role, created_at, updated_at)
VALUES (
           gen_random_uuid(),
           'Admin',
           'admin@fingan.com',
           '01152368475',
           '$2y$10$d6uKQM81CVnVEyoYtamyxOt8KVj8bn0Ue7Zqz2vUGBJjMAPM34rdK',
           TRUE,
           'ADMIN',
           now(),
           now()
       );