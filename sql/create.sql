-- Uppgift 1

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

-- Uppgift 2

insert into instructor (name, phone)
values
    ('Worgen Druid', '0700000000'),
    ('Human Paladin', '0701111111');

insert into workout_class (name, weekday, start_time, max_spots, instructor_id)
values
    ('Bear Form Strength', 'MONDAY', '09:00:00', 15, 1),
    ('Cat Form Cardio', 'MONDAY', '14:30:00', 20, 1),
    ('Moonkin Yoga', 'WEDNESDAY', '10:00:00', 12, 1),
    ('Travel Form Endurance', 'FRIDAY', '16:00:00', 25, 1);

-- Uppgift 3

select *
from workout_class
where weekday = 'MONDAY'
order by start_time;

select workout_class.name as workout, instructor.name as instructor
from workout_class
join instructor on workout_class.instructor_id = instructor.id;

select count(workout_class.id) as classes, instructor.name
from instructor
left join workout_class on instructor.id = workout_class.instructor_id
group by instructor.id;

select count(workout_class.id) as classes, instructor.name
from instructor
left join workout_class on instructor.id = workout_class.instructor_id
group by instructor.id
having count(workout_class.id) = 0;
