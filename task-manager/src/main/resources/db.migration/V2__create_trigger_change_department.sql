CREATE OR REPLACE FUNCTION change_department()
    RETURNS trigger AS
$$
BEGIN
    UPDATE   "employee" SET department_id =16  WHERE department_id is null;
    RETURN new;
END;
$$ LANGUAGE plpgsql;

CREATE Trigger "update_dep_id_trigger"
    AFTER delete ON taskmanager.department
    FOR EACH ROW
EXECUTE FUNCTION change_department();