DROP DATABASE IF EXISTS gymdb;
CREATE DATABASE gymdb;
USE gymdb;

create table instructor (
    id int auto_increment,
    name varchar(255) not null,
    phone varchar(10) not null,
    primary key (id)
);

create table workout_class (
    id int auto_increment,
    name varchar(255) not null,
    weekday enum(
        'MONDAY',
        'TUESDAY',
        'WEDNESDAY',
        'THURSDAY',
        'FRIDAY',
        'SATURDAY',
        'SUNDAY'
        ) not null,
    start_time time not null,
    max_spots int not null,
    instructor_id int not null,
    primary key (id),
    foreign key (instructor_id) references instructor (id),
    check (max_spots > 0)
);