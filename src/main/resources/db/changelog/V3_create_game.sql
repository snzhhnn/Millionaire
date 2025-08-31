CREATE TABLE IF NOT EXISTS game (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    start_date DATE NOT NULL,
    winning_amount Integer CHECK (winning_amount >= 0 AND winning_amount <= 1000000),
    user_id UUID NOT NULL,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES "users" (id)
);
