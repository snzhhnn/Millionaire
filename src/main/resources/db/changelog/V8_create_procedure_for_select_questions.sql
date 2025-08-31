CREATE OR REPLACE FUNCTION get_random_questions()
RETURNS TABLE(id UUID, question VARCHAR, answers VARCHAR[], right_answer INT, levels INT[]) AS $BODY$
DECLARE
rec RECORD;
    used_questions UUID[] := '{}';
BEGIN
FOR i IN 1..15 LOOP
SELECT * INTO rec
FROM public.question q
WHERE i = ANY(q.levels)
  AND q.id NOT IN (SELECT unnest(used_questions))
ORDER BY RANDOM()
    LIMIT 1;

IF rec IS NOT NULL THEN
            used_questions := array_append(used_questions, rec.id);
RETURN QUERY SELECT rec.id, rec.question, rec.answers, rec.right_answer, rec.levels;
END IF;
END LOOP;
END;
$BODY$
LANGUAGE plpgsql;