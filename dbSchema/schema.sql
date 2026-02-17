create table students (
    id integer primary key,
    name text not null,
    email text not null unique
);

create table courses (
    id integer primary key,
    title text not null,
    maxseats integer not null check (maxseats > 0)
);

create table enrollments (
    studentid integer references students(id) on delete cascade,
    courseid integer references courses(id) on delete cascade,
    enrolledat timestamp default now(),
    primary key (studentid, courseid)
);
