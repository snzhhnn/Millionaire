CREATE TABLE IF NOT EXISTS question (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    question varchar(256) NOT NULL,
    answers varchar[4] NOT NULL,
    right_answer INTEGER NOT NULL,
    levels integer[15] NOT NULL,
    CONSTRAINT chk_right_answer CHECK (
        right_answer BETWEEN 1 AND 4
    ),
    CONSTRAINT chk_min_level CHECK (
        array_length(levels, 1) > 0
    )
);