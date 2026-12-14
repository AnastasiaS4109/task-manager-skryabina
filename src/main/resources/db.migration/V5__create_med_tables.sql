create table taskmanager.users
(

    username text,
    password text,
    enabled  boolean
);

create table taskmanager.hospital
(
    id     serial primary key,
    name   varchar(200),
    city   text,
    rating int
);

create table taskmanager.medical_department
(
    id        serial primary key,
    name      text,
    service   text,
    key_words text[]
);
create table taskmanager.medical_staff
(
    id                    serial primary key,
    hospital_id           int,
    constraint fk_h_id foreign key (hospital_id) references taskmanager.hospital (id),
    surname               varchar(200),
    name                  varchar(200),
    middle_name           varchar(200),
    medical_department_id int,
    constraint m_d_id foreign key (medical_department_id) references taskmanager.medical_department (id),
    position              varchar(200),
    rating                int

);

create table taskmanager.doctor
(
    id                    serial primary key,
    hospital_id           int,
    constraint fk_h_id foreign key (hospital_id) references taskmanager.hospital (id),
    surname               varchar(200),
    name                  varchar(200),
    middle_name           varchar(200),
    medical_department_id int,
    constraint m_d_id foreign key (medical_department_id) references taskmanager.medical_department (id),
    position              varchar(200),
    rating                int,
    special_position      varchar(200)
) INHERITS (taskmanager.medical_staff);
create table taskmanager.medical_supervisor
(
    telephone text
) INHERITS (taskmanager.medical_staff);



create table taskmanager.patient
(
    id            serial primary key,
    surname       varchar(200),
    name          varchar(200),
    middle_name   varchar(200),
    snils         int unique,
    date_of_birth date,
    address       text,
    category      text
);

create table taskmanager.retiree
(

) INHERITS (taskmanager.patient);
create table taskmanager.invalid
(
    disablement_group int
) INHERITS (taskmanager.patient);
create table taskmanager.normal
(
) INHERITS (taskmanager.patient);



CREATE TYPE taskmanager.discussion_category AS
(
    percent int,
    details text[]
);




create table taskmanager.appointment
(
    id               serial,
    city             varchar(200),
    hospital_id        int,
    medical_department_id        int,
    doctor_id        int,
    patient_id       int,
    constraint fk_d_id foreign key (doctor_id) references taskmanager.doctor (id),
    constraint fk_p_id foreign key (patient_id) references taskmanager.normal (id),
    appointment_date date,
    appointment_time taskmanager.timerange,
    discussion_id    int,
    primary key(id, appointment_date)

) PARTITION BY RANGE (appointment_date);

CREATE TABLE taskmanager.archive_appointment PARTITION OF taskmanager.appointment
    FOR VALUES FROM (MINVALUE) TO ('2025-12-31');
CREATE TABLE taskmanager.appointment2026_01_01_2026_10_02 PARTITION OF taskmanager.appointment
    FOR VALUES FROM ('2026-01-01') TO ('2026-10-02');

create table taskmanager.discussion
(
    id             serial primary key,
    appointment_id int,
    constraint fk_ap_id foreign key (appointment_id) references taskmanager.appointment (id) on delete cascade,
    discussion     discussion_category[],
    points         int
);

create table taskmanager.discussion_llm (parent_id int, id int , child_id int,primary key(parent_id, id ,child_id) );
create table taskmanager.discussion_llm (parent_id int, id int, child_id int);

