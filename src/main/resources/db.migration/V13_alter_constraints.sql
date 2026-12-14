alter table taskmanager.medical_staff drop constraint fk_h_id;
alter table taskmanager.medical_staff add constraint fk_h_id foreign key (hospital_id) references taskmanager.hospital(id) on delete cascade;
alter table taskmanager.doctor drop constraint fk_h_id;
alter table taskmanager.doctor add constraint fk_h_id foreign key (hospital_id) references taskmanager.hospital(id) on delete cascade;

alter table taskmanager.medical_supervisor add constraint fk_h_id foreign key (hospital_id) references taskmanager.hospital(id) on delete cascade;

alter table taskmanager.appointment drop constraint fk_d_id;
alter table taskmanager.appointment add constraint fk_d_id foreign key (doctor_id) references taskmanager.doctor(id) on delete cascade;

alter table taskmanager.archive_appointment drop constraint fk_d_id;
alter table taskmanager.archive_appointment add constraint fk_d_id foreign key (doctor_id) references taskmanager.doctor(id) on delete cascade;
