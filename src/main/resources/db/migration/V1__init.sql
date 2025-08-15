create table if not exists platforms (
    id bigserial primary key,
    name varchar(100) not null unique,
    slug varchar(100) not null unique
);

create table if not exists games (
    id bigserial primary key,
    title varchar(200) not null,
    platform_id bigint not null references platforms(id),
    status varchar(20) not null,
    owned boolean not null default false,
    started_at date,
    finished_at date,
    rating integer,
    notes varchar(2000),
    created_at timestamp with time zone not null,
    updated_at timestamp with time zone not null
);

create index if not exists idx_games_title on games (lower(title));
create index if not exists idx_games_status on games (status);
create index if not exists idx_games_platform on games (platform_id);

