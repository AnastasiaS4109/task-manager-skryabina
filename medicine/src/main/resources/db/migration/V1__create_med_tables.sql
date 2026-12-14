create schema taskmanager;
create table taskmanager.hospital
(
    id     serial primary key,
    name   varchar(200),
    city   text,
    rating int
);


