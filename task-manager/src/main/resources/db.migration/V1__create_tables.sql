create table taskmanager.department (id serial primary key not null, name varchar(200));
create table taskmanager.task (uuid uuid primary key,code varchar(200), name varchar(200),description varchar(200),priority varchar(200),status varchar(200),category varchar(200),creation_date date, term date );
create table taskmanager.archive_task (uuid uuid primary key,code varchar(200), name varchar(200),description varchar(200),priority varchar(200),status varchar(200),category varchar(200),creation_date date, term date );

create table taskmanager.empinformation (id serial primary key, date_of_birth date,citizenship varchar(200),address text,salary int);
create table taskmanager.employee (id serial primary key, name varchar(200),middle_name varchar(200),surname varchar(200),position varchar(200),department varchar(200), department_id int,empinformation_id int, constraint fk_e_d foreign key (department_id) references taskmanager.department(id)on delete set null,constraint fk_e_e foreign key (empinformation_id) references taskmanager.empinformation(id) );
create table taskmanager.employee_task (employee_id int, task_uuid uuid, primary key(employee_id, task_uuid ), constraint fk_e_id foreign key(employee_id) references taskmanager.employee(id),constraint fk_t_id foreign key(task_uuid) references taskmanager.task(uuid));
drop table taskmanager.discussion_llm;
create table taskmanager.discussion_llm (parent_id int, id int, child_id int, primary key(parent_id, id, child_id))
;
create table taskmanager.llm_object (id serial primary key, question text, words_for_query text, sentence text, following_sentence text);