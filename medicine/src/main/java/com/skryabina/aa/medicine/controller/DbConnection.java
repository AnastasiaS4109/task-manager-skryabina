package skryabina.aa.task.controller.medicine;

import skryabina.aa.task.supplementary.LlmCreator;

import java.sql.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;


public class DbConnection {

    private static final String DATABASE = "manager";
    private static final String SCHEMA = "taskmanager";

    public static Connection createConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:postgresql://localhost:5438/" + DATABASE + "?currentSchema=" + SCHEMA  ,"postgres", "12345");

    }

    public static String getDataBase() {
        return DATABASE;
    }

    public static String getSchema() {
        return SCHEMA;
    }

    public static int createTable(String table, String creation) throws SQLException {
        int i = 0;
        try (Connection connection = DbConnection.createConnection();
             Statement statement = connection.createStatement()) {
            i = statement.executeUpdate("CREATE TABLE " + table + creation);
        }
        return i;
    }

    public static ArrayList<LlmCreator.LlmObjSupplementary> select(String query) throws SQLException {
        ResultSet resultSet;
        String value = "";
        ArrayList<LlmCreator.LlmObjSupplementary> arrayListSuppl = new ArrayList<>();
        try (Connection connection = DbConnection.createConnection();
             Statement statement = connection.createStatement()) {
            resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                LlmCreator.LlmObjSupplementary llmObjSuppl = new LlmCreator.LlmObjSupplementary(
                        resultSet.getInt(1),
                        resultSet.getInt(2),
                        resultSet.getInt(3),
                        resultSet.getString(4),
                        resultSet.getString(5));
                arrayListSuppl.add(llmObjSuppl);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        arrayListSuppl.stream().forEach(ls -> System.out.println("/n"+ls));
        return arrayListSuppl;
    }


        public static void insert(String cityValue,int hospitalId,   int medicalDepartmentId,
         int doctorId,int patientId,
                Date date, String appointmentTime) throws SQLException {
        String schema = DbConnection.getSchema();
        try (Connection connection = DbConnection.createConnection();
             Statement statement = connection.createStatement()) {
            System.out.println("JDBC APP_TIME"+appointmentTime);
             int i0 = statement.executeUpdate("insert into taskmanager.appointment ( city, hospital_id, medical_department_id, doctor_id, patient_id, appointment_date, appointment_time) values ('"+cityValue+"', "+hospitalId+", "+medicalDepartmentId+ ", "+ doctorId+ ", "+patientId+", '"+date+"', '"+appointmentTime+"');");
//            int i = statement.executeUpdate("insert into taskmanager.appointment ( city, hospital_id, medical_department_id, doctor_id, patient_id, appointment_date, appointment_time) values ('Москва',5,10,10,2,'2026-12-03', '[09:00,10:00]');");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void main(String[] args) throws SQLException {
        LocalDate localDate = LocalDate.of(2026, 12, 2);
        ZoneId zoneId = ZoneId.systemDefault(); // или, например, ZoneId.of("Europe/Moscow")

        Instant instant = localDate.atStartOfDay(zoneId).toInstant();
//        DbConnection.createTable("appointment", " partition of appointment for values from ('2026-10-04') to ('2026-10-11')");
//DbConnection.insert("Самара", 5,10,10,2,Date.from(instant),"[09:00,10:00]");
LocalDateTime localDateTime = LocalDateTime.of(2026,10,7,22,34,13);
        System.out.println(localDateTime.toString());
    }
}

