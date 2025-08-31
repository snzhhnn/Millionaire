CREATE TABLE IF NOT EXISTS achievement_user (
    achievement_id UUID DEFAULT gen_random_uuid() NOT NULL,
    user_id UUID NOT NULL,
    CONSTRAINT pk_achievement_user PRIMARY KEY (achievement_id, user_id),
    CONSTRAINT fk_achievement FOREIGN KEY (achievement_id) REFERENCES "achievement" (id),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES "users" (id)
);