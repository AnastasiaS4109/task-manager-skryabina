ALTER TABLE taskmanager.appointment ALTER COLUMN discussion_id SET DEFAULT null;
ALTER TABLE taskmanager.appointment ALTER COLUMN discussion_id Type bigint;
alter table taskmanager.llm_obj add column points int;
alter table taskmanager.appointment alter column appointment_time type varchar(200);
alter table taskmanager.patient drop column category;
alter table taskmanager.patient add column dtype text;