CREATE TABLE IF NOT EXISTS users (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    username varchar(30) NOT NULL UNIQUE,
    password bytea NOT NULL,
    email varchar(50) NOT NULL UNIQUE,
    role varchar(10) NOT NULL,
    CONSTRAINT chk_email_format CHECK (
        email ~* '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$'
    )
);