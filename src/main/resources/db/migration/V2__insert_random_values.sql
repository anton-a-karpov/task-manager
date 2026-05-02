INSERT INTO tasks (title, completed)
SELECT
    titles[(random() * (array_length(titles, 1) - 1) + 1)::int],
    (random() > 0.5)
FROM generate_series(1, 100),
        LATERAL (
                 SELECT ARRAY[
                        'Buy groceries',
                        'Write report',
                        'Fix bug in API',
                        'Call client',
                        'Prepare presentation',
                        'Clean workspace',
                        'Update documentation',
                        'Deploy to production',
                        'Review pull requests',
                        'Plan sprint'
    ] AS titles
    ) t;