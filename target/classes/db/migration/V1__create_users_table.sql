create table users (
    id bigserial primary key,
    name varchar(100) not null,
    email varchar(255) not null,
    password varchar(255) not null,
    role varchar(20) not null,
    created_at timestamp not null,
    updated_at timestamp not null
);

create unique index ux_users_email on users (email);
create index idx_users_role on users (role);