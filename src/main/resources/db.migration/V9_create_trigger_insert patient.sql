
CREATE OR REPLACE FUNCTION insert_patient()
    RETURNS trigger AS $$
BEGIN
    INSERT INTO taskmanager.normal (id, surname, name, middle_name, snils,date_of_birth, address)
    VALUES (NEW.id, NEW.surname, NEW.name, NEW.middle_name, NEW.snils,NEW.date_of_birth,NEW.address);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER insert_patient_trigger
    AFTER INSERT ON taskmanager.patient
    FOR EACH ROW
EXECUTE PROCEDURE insert_patient();