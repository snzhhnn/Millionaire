CREATE TABLE IF NOT EXISTS achievement (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    title varchar(256) NOT NULL,
    description varchar(500) NOT NULL
);