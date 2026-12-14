package skryabina.aa.task.controller.medicine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import skryabina.aa.task.entity.medicine.Appointment;
import skryabina.aa.task.entity.medicine.Hospital;
import skryabina.aa.task.entity.medicine.MedicalDepartment;
import skryabina.aa.task.entity.medicine.patient.Normal;
import skryabina.aa.task.model.AppointmentDTO;
import skryabina.aa.task.model.DoctorDTO;
import skryabina.aa.task.model.DtoEntityConverter;
import skryabina.aa.task.service.LlmObjService;
import skryabina.aa.task.service.med.AppointmentService;
import skryabina.aa.task.service.med.HospitalService;
import skryabina.aa.task.service.med.MedicalDepartmentService;
import skryabina.aa.task.service.med.medicalStaff.DoctorService;
import skryabina.aa.task.service.med.medicalStaff.patient.NormalService;
import skryabina.aa.task.supplementary.CITY;
import skryabina.aa.task.supplementary.Supplementary;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

import java.sql.SQLException;
import java.text.ParseException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class AppointmentController {
    @Autowired
    private Supplementary supplementary;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private HospitalService hospitalService;
    private static final ArrayList<String> TIME_INTERVALS = new ArrayList<>(List.of("[07:00,07:30]", "[07:30,08:00]", "[08:00,08:30]",
            "[08:30,09:00]", "[09:00,09:30]", "[09:30,10:00]", "[10:00,10:30]", "[10:30,11:00]", "[11:00,11:30]",
            "[11:30,12:00]", "[12:00,12:30]", "[12:30,13:00]", "[13:00,13:30]", "[14:00,14:30]",
            "[14:30,15:00]", "[15:00,15:30]", "[15:30,16:00]", "[16:00,16:30]", "[16:30,17:00]", "[17:00,17:30]",
            "[17:30,18:00]"));


    @Autowired
    private MedicalDepartmentService medicalDepartmentService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private NormalService normalService;

    @Autowired
    private LlmObjService llmObjService;

    @Autowired
    private DtoEntityConverter dtoEntityConverter;

    @RequestMapping(value = "/save/doctor/id", method = RequestMethod.POST)
    public @ResponseBody String saveDoctorId(@RequestParam(value = "value", required = false) String value) {
        System.out.println("DOCTOR-ID-TO_SAVE: "+value);
        supplementary.fillInModelAndView("doctorId",value);

        return "DoctorId saved";
    }

    @RequestMapping(value = "/list/appointment")
    public String listAppointments(Model model) {
        Set<Appointment> setOfAppointments = appointmentService.getAllAppointments();
        System.out.println("SET-OF-APPOINTMENTS"+setOfAppointments.size());
        Set<AppointmentDTO> setOfAppointmentsDto = setOfAppointments.stream().map(a->dtoEntityConverter.convert(a)).collect(Collectors.toSet());
        setOfAppointments.stream().forEach(a -> System.out.println(a));
        supplementary.fillInModel(model, "setOfAppointments", setOfAppointments);
        return "/med/llm/administrator/appointment/set_of_appointments";
    }



    @RequestMapping(value = "/save/administrator/appointment", method = RequestMethod.POST)
    public String saveAppointment(Model model, AppointmentDTO appointmentDto) throws ParseException {
        System.out.println("Appointment_DTO:  " + appointmentDto);
        System.out.println("DOC_ID");
        System.out.println("DOC_ID"+String.valueOf(supplementary.getModelAndView().getModelMap().get("doctorId")));
        System.out.println("SNILS");
        System.out.println("SNILS"+String.valueOf(supplementary.getModelAndView().getModelMap().get("patientSnils")));
        appointmentDto.setDoctorId(String.valueOf(supplementary.getModelAndView().getModelMap().get("doctorId")));
        appointmentDto.setPatientSnils(String.valueOf(supplementary.getModelAndView().getModelMap().get("patientSnils")));
        System.out.println("Appointment_DTO:  " + appointmentDto);
        System.out.println("DEP_NAME: "+appointmentDto.getMedicalDepartment());
        String medicalDepartment= appointmentDto.getMedicalDepartment();
        appointmentDto.setMedicalDepartment(Arrays.stream(medicalDepartment.
                replaceAll("\"", "").split(" ")).filter(word->!word.equals("Консультация")&&
                !word.equals("Операция")).collect(Collectors.joining(" ")));
        System.out.println("Appointment_DTO1:  " + appointmentDto);
        Appointment appointment = dtoEntityConverter.convert(appointmentDto);
        System.out.println("Apt:  " + appointment);

        appointmentService.saveAppointment(appointment);
        System.out.println("BEFORE_GETTING_SET");
        System.out.println(appointmentService.getAllAppointments());
        Set<AppointmentDTO> setOfAppointmentsDto = appointmentService.getAllAppointments().stream().map(a->dtoEntityConverter.convert(a)).collect(Collectors.toSet());
        System.out.println("SET-ADMIN-APP"+setOfAppointmentsDto);
        supplementary.fillInModel(model, "setOfAppointmentsDto", setOfAppointmentsDto);
        return "/med/llm/administrator/appointment/set_of_appointments";
    }


    @RequestMapping (value = "/save/patient/appointment/attributes", method = RequestMethod.GET)
    public  @ResponseBody  String saveAppointment( Model model,@RequestParam(value = "value", required = false) String value) throws SQLException, ParseException {
        System.out.println("SAVE_PATIENT_APPOINTMENT");
        System.out.println("ПОЛУЧЕНы значение АТА: " + value);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(value);
        String city = rootNode.findValue("stringArray").asArray().get(0).toString().replaceAll("\"", "");
        System.out.println("CITY: ");
        String medicalDepartment = Arrays.stream(rootNode.findValue("stringArray").asArray().get(1).toString().
                replaceAll("\"", "").split(" ")).filter(word->!word.equals("Консультация")&&
                !word.equals("Операция")).collect(Collectors.joining(" "));;
        System.out.println("MED_DEP: "+medicalDepartment);
        String hospital = rootNode.findValue("stringArray").asArray().get(2).toString().replaceAll("\"", "");
        System.out.println("HOSP: "+hospital);
        String doctorId = rootNode.findValue("stringArray").asArray().get(3).toString().replaceAll("\"", "");
        System.out.println("D_ID: "+doctorId);
        String patientSnils= rootNode.findValue("stringArray").asArray().get(4).toString().replaceAll("\"", "");
        System.out.println("SNILS: "+patientSnils);
        String appointmentDate = rootNode.findValue("stringArray").asArray().get(5).toString().replaceAll("\"", "");
        System.out.println("AP_DATE: "+appointmentDate);
        String appointmentTime = rootNode.findValue("stringArray").asArray().get(6).toString().replaceAll("\"", "");
        System.out.println("AP_TIME: "+appointmentTime);
        AppointmentDTO appointmentDto= new AppointmentDTO(city,medicalDepartment,hospital,doctorId,patientSnils,appointmentDate,appointmentTime);

        System.out.println("Appointment_DTO:  " + appointmentDto);
        System.out.println("DEP_NAME: "+appointmentDto.getMedicalDepartment());
        Appointment appointment = dtoEntityConverter.convert(appointmentDto);
        System.out.println("Apt:  " + appointment.getAppointmentTime());
     supplementary.fillInModelAndView("appointment",appointment);
        JsonNode jsonNode = new ObjectMapper().createObjectNode()
                .put("answer", "Done!");
        return jsonNode.toString();
    }


   @RequestMapping (value = "/save/patient/appointment")
    public  String saveAppointment( Model model) throws SQLException, ParseException {
    System.out.println("SAVING!!");
     Appointment appointment =(Appointment) supplementary.getModelAndView().getModelMap().getAttribute("appointment");
       System.out.println("JDBC-SAVE_BEFORE");
       DbConnection.insert(appointment.getCity(), appointment.getHospitalId(),appointment.getMedicalDepartmentId(),
               appointment.getDoctorId(),appointment.getPatientId(),appointment.getAppointmentDate(),appointment.getAppointmentTime());
       System.out.println("JDBC-SAVE_AFTER");
    System.out.println("TO_SET_OF_APPOINTMENTS");
    Set<Appointment> setOfAppointments=appointmentService.getAllAppointments();
       Set<AppointmentDTO> setOfAppointmentsDto=setOfAppointments.stream().map(a->dtoEntityConverter.convert(a)).collect(Collectors.toSet());
       System.out.println("LIST_BEFORE_SAVE: "+setOfAppointmentsDto);
       supplementary.fillInModel(model,"setOfAppointmentsDto",setOfAppointmentsDto);
    return "/med/llm/administrator/appointment/set_of_appointments";
    }
    @RequestMapping(value = "/add/medical/appointment")
    public String addAppointment(Model model) {
        Set<String> cities = new TreeSet<>(Set.of(CITY.MOSCOW.getValue(), CITY.ST_PETERSBURG.getValue(), CITY.SAMARA.getValue(), CITY.NIZHNY_NOVGOROD.getValue()));
        Set<Hospital> setOfHospitalsMoskva = new TreeSet(hospitalService.getAllHospitalsMoskva().stream().map(Hospital::getName).collect(Collectors.toSet()));
        Set<Hospital> setOfHospitalsStPetersburg = new TreeSet(hospitalService.getAllHospitalsStPetersburg().stream().map(Hospital::getName).collect(Collectors.toSet()));
        Set<Hospital> setOfHospitalsSamara = new TreeSet(hospitalService.getAllHospitalsSamara().stream().map(Hospital::getName).collect(Collectors.toSet()));
        Set<Hospital> setOfHospitalsNizhnyNovgorod = new TreeSet(hospitalService.getAllHospitalsNizhnyNovgorod().stream().map(Hospital::getName).collect(Collectors.toSet()));
        Set<Hospital> setOfMedicalDepartments = new TreeSet(medicalDepartmentService.getAllMedicalDepartments().stream().map(md -> (md.getName()) + " " + md.getService()).collect(Collectors.toSet()));
        ;


        supplementary.fillInModel(model, "setOfCities", cities);
        supplementary.fillInModel(model, "setOfHospitalsMoskva", setOfHospitalsMoskva);
        supplementary.fillInModel(model, "setOfHospitalsStPetersburg", setOfHospitalsStPetersburg);
        supplementary.fillInModel(model, "setOfHospitalsSamara", setOfHospitalsSamara);
        supplementary.fillInModel(model, "setOfHospitalsNizhnyNovgorod", setOfHospitalsNizhnyNovgorod);
        supplementary.fillInModel(model, "setOfMedicalDepartments", setOfMedicalDepartments);
        AppointmentDTO appointmentDto = new AppointmentDTO();
        supplementary.fillInModel(model, "appointmentDto", appointmentDto);
        return "/med/llm/administrator/appointment/add_appointment";
    }

    @GetMapping(value = "/check/matching/by/medical/department/choice")
    public @ResponseBody String checkMatchingByMedicalDepartmentChoice(Model model, @RequestParam(value = "value", required = false) String value) {
        System.out.println("ПОЛУЧЕНО значение: " + value);
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        System.out.println("1: " + setOfMedicalDepartments);
        MedicalDepartment medicalDepartment = null;
        String wordsForQueryForMedDep = "";
        for (MedicalDepartment md : setOfMedicalDepartments) {
            System.out.println("md: " + md);
            wordsForQueryForMedDep = "";
            String[] keywords = md.getKeywords();
            System.out.println("keywords: " + keywords);
            if (keywords != null) {
                for (int i = 0; i < keywords.length; i++) {
                    if (keywords[i] == "") continue;
                    wordsForQueryForMedDep = wordsForQueryForMedDep.concat("(");
                    keywords[i] = keywords[i].replaceAll("\\s+", "&");
                    keywords[i] = keywords[i].replaceAll(",", "|");
                    wordsForQueryForMedDep = wordsForQueryForMedDep.concat(keywords[i]);
                    wordsForQueryForMedDep = wordsForQueryForMedDep.concat(")");
                    if (i < keywords.length - 1 && keywords[i + 1] != "") {
                        wordsForQueryForMedDep = wordsForQueryForMedDep.concat("|");
                    }
                }
                System.out.println("111wordsForQueryForMedDep " + wordsForQueryForMedDep);
                if (medicalDepartmentService.checkMatching(value.toLowerCase(), wordsForQueryForMedDep.toLowerCase())) {
                    System.out.println("HERE!");
                    medicalDepartment = md;
                }
            }
        }

        System.out.println("MEDICAL_DEPARTMENT: " + medicalDepartment);
        supplementary.fillInModel(model, "medicalDepartment", medicalDepartment);
        supplementary.fillInModelAndView("medicalDepartment", medicalDepartment);
        JsonNode jsonNode = new ObjectMapper().createObjectNode()
                .put("mdepartment", medicalDepartment.getName() + " " + medicalDepartment.getService());
        return jsonNode.toString();
    }

    @GetMapping(value = "/define/doctors/list")
    public @ResponseBody String defineDoctorsList(@RequestParam(value = "value", required = false) String value) {
        System.out.println("Получено значение: " + value);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(value);
        String selectedHospitalName = rootNode.findValue("stringArray").asArray().get(0).toString();
        String selectedMedicalDepartmentName = rootNode.findValue("stringArray").asArray().get(1).toString();
        System.out.println(selectedHospitalName + "1_____1" + selectedMedicalDepartmentName);
        Set<DoctorDTO> setOfDoctorsDto0 = doctorService.getAllDoctors().stream().map(d -> {
            String name0 = d.getMedicalDepartmentName();
            System.out.println("NAME0: " + name0);
            String name = (name0 + " " + (name0.equals("Хирургическое отделение 2") ? "Операция" : "Консультация"));
            d.setMedicalDepartmentName(name);
            System.out.println("NAME: " + name);
            System.out.println("D: " + d);
            return d;
        }).collect(Collectors.toSet());
        System.out.println("1SET: " + setOfDoctorsDto0.size());
        Set<DoctorDTO> setOfDoctorsDto = setOfDoctorsDto0.stream().filter(d -> {
            System.out.println(d.getHospitalName() + "  " + d.getMedicalDepartmentName());
            return d.getHospitalName().equals(selectedHospitalName.replaceAll("\"", "")) && d.getMedicalDepartmentName().
                    equals(selectedMedicalDepartmentName.replaceAll("\"", ""));
        }).collect(Collectors.toSet());
        System.out.println("1SET: " + setOfDoctorsDto);

        ObjectMapper objectMapper = new ObjectMapper();
        ArrayNode arrayNode = objectMapper.createArrayNode();
        for (DoctorDTO doctorDto : setOfDoctorsDto) {
            ObjectNode objectNode = objectMapper.createObjectNode();
            objectNode.put("id", doctorDto.getId());
            objectNode.put("surname", doctorDto.getSurname());
            objectNode.put("name", doctorDto.getName());
            objectNode.put("midleName", doctorDto.getMiddleName());
            objectNode.put("hospitalName", doctorDto.getHospitalName());
            objectNode.put("medicalDepartmentName", doctorDto.getMedicalDepartmentName());
            objectNode.put("position", doctorDto.getPosition());
            objectNode.put("specialPosition", doctorDto.getSpecialPosition());
            objectNode.put("rating", doctorDto.getRating());
            // Добавьте другие поля...
            arrayNode.add(objectNode);
        }
        ObjectNode messageNode = objectMapper.createObjectNode();
        System.out.println("RESPONSE___: " + messageNode.put("array", java.lang.String.valueOf(arrayNode)));
        return messageNode.toString();
    }

    @GetMapping(value = "/find/patient/by/snils")
    public @ResponseBody String findPatientBySnils(Model model, @RequestParam(value = "value", required = false) String value) {
        System.out.println("ПОЛУЧЕНО значение: " + value);
        Normal patient = normalService.findBySnils(Integer.valueOf(value));
        System.out.println("PATIENT"+patient);
        supplementary.getModelAndView().getModelMap().addAttribute("patientSnils",patient.getSnils());
        ObjectNode objectNode = new ObjectMapper().createObjectNode();
        objectNode.put("patientId", patient.getId());
        objectNode.put("patientSurname", patient.getSurname());
        objectNode.put("patientName", patient.getName());
        objectNode.put("patientMiddleName", patient.getMiddleName());
        JsonNode jsonNode = objectNode;
        return jsonNode.toString();
    }


    @GetMapping(value = "/define/appointment/time")
    public @ResponseBody String defineAppointmentTime(@RequestParam(value = "value", required = false) String value) throws SQLException {
        System.out.println("ПОЛУЧЕНы значение АТА: " + value);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(value);

        String medicalDepartment = Arrays.stream(rootNode.findValue("stringArray").asArray().get(0).toString().replaceAll("\"", "").
                split(" ")).filter(word->!word.equals("Консультация")&&!word.equals("Операция")).collect(Collectors.joining(" "));
        System.out.println(medicalDepartment);
        String hospital = rootNode.findValue("stringArray").asArray().get(1).toString().replaceAll("\"", "");
        int doctorId = Integer.parseInt(rootNode.findValue("stringArray").asArray().get(2).toString().replaceAll("\"", ""));
        supplementary.fillInModelAndView("doctorId",doctorId);
        String appointmentDate= rootNode.findValue("stringArray").asArray().get(3).toString().replaceAll("\"", "");
        System.out.println(medicalDepartment + " " + hospital+" "+doctorId+" "+appointmentDate);

        int medicalDepartmentId=medicalDepartmentService.getMedicalDepartmentIdByMedicalDepartmentName(medicalDepartment);
        int hospitalId=hospitalService.getHospitalIdByName(hospital);

        LocalDate date = LocalDate.parse(appointmentDate, DateTimeFormatter.ISO_DATE);
        String firstDayOfWeek = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).toString();
        String lastDayOfWeek = date.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)).toString();
        System.out.println("Начало недели: " + firstDayOfWeek);
        System.out.println("Конец недели: " + lastDayOfWeek);
        String firstDayOfWeekMod = firstDayOfWeek.replaceAll("-", "_");
        String lastDayOfWeekMod = lastDayOfWeek.replaceAll("-", "_");
        System.out.println("Начало недели: " + firstDayOfWeekMod);
        System.out.println("Конец недели: " + lastDayOfWeekMod);
        String partitionToCreate = "appointment_from_" + firstDayOfWeekMod + "_till_" + lastDayOfWeekMod;
        System.out.println("Партиция: " + partitionToCreate);
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode messageNode = objectMapper.createObjectNode();
        ArrayNode arrayNode = objectMapper.createArrayNode();
        if (!appointmentService.verifyPartitionExists(partitionToCreate)) {
            System.out.println("CREATE");
            DbConnection.createTable(partitionToCreate, " partition of appointment for values from ('" + firstDayOfWeek + "') to ('" + lastDayOfWeek + "')");

            for (String time : TIME_INTERVALS) {
                ObjectNode objectNode = objectMapper.createObjectNode();
                objectNode.put("time", time);
                arrayNode.add(objectNode);
            }
            System.out.println("RESPONSE___: " + messageNode.put("array", java.lang.String.valueOf(arrayNode)));
        } else {
            System.out.println("TIME_INTERVALS");
            ArrayList<?> timeIntervals = appointmentService.getTimeIntervals(hospitalId,medicalDepartmentId,doctorId,date);
            System.out.println("TIME_INTERVALS: " + timeIntervals);
            List<String> timeIntervalsMod=timeIntervals.stream().map(ti -> {
                System.out.println("TI_TO_STRING: "+ti.toString());
                 String ti1=ti.toString().replaceAll(":00]", "]");
                return ti1.replaceAll(":00,", ",");
            }).toList();
            System.out.println("TIME_INTERVALS 2: " + timeIntervalsMod);
            List<String> timeIntervalsFiltered = TIME_INTERVALS.stream().filter(time ->
                    timeIntervalsMod.stream().noneMatch(timeInt -> timeInt.equals(time))).toList();
            for (String time : timeIntervalsFiltered) {
                ObjectNode objectNode = objectMapper.createObjectNode();
                objectNode.put("time", time);
                arrayNode.add(objectNode);
            }
            System.out.println("RESPONSE___: " + messageNode.put("array", java.lang.String.valueOf(arrayNode)));
        }
        return messageNode.toString();
    }
}

