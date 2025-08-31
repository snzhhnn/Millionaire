CREATE FUNCTION change_question_by_level(level INT, used_questions UUID[])
    RETURNS TABLE(id UUID, question VARCHAR, answers VARCHAR[], right_answer INT, levels INT[]) AS $BODY$
DECLARE
rec RECORD;
BEGIN
SELECT q.id, q.question, q.answers, q.right_answer, q.levels
INTO rec
FROM public.question q
WHERE level = ANY(q.levels)
  AND q.id NOT IN (SELECT unnest(used_questions))
ORDER BY RANDOM()
    LIMIT 1;

IF FOUND THEN
        RETURN QUERY SELECT rec.id, rec.question, rec.answers, rec.right_answer, rec.levels;
END IF;

    RETURN;
END;
$BODY$
LANGUAGE plpgsql;