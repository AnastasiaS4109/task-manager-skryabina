CREATE OR REPLACE FUNCTION taskmanager.transfer_task_to_archive()
    RETURNS trigger AS
$$
BEGIN
    WITH moved_rows AS (
        DELETE FROM taskmanager.task
            WHERE creation_date < '2026-09-01'and status='Готово'
            RETURNing *
    )
    INSERT INTO taskmanager.archive_task SELECT * FROM moved_rows;
    return new;
END;
$$ LANGUAGE plpgsql;

CREATE Trigger "transfer_task_to_archive_trigger"
    AFTER insert or update ON taskmanager.task
    FOR EACH ROW
EXECUTE FUNCTION taskmanager.transfer_task_to_archive();