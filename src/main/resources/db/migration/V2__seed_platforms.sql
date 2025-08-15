insert into platforms (name, slug) values
    ('PC', 'pc') on conflict do nothing;

insert into platforms (name, slug) values
    ('PlayStation', 'playstation') on conflict do nothing;

insert into platforms (name, slug) values
    ('Xbox', 'xbox') on conflict do nothing;

insert into platforms (name, slug) values
    ('Nintendo Switch', 'switch') on conflict do nothing;

insert into platforms (name, slug) values
    ('Other', 'other') on conflict do nothing;

