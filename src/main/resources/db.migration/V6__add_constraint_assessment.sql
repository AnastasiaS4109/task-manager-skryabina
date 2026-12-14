alter table taskmanager.appointment add constraint fk_as_id foreign key (discussion_id) references discussion(id);
alter table taskmanager.discussion drop constraint fk_ap_id;
alter table taskmanager.discussion add constraint fk_ap_id foreign key (appointment_id) references taskmanager.appointment(id) on delete cascade;