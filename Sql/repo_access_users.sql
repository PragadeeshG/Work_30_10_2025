create table if not exists repo_access_users(
repo_id bigint not null,
user_access_psid varchar(255) null,
user_access_name varchar(255) null,
user_access_email varchar(255) null,
action_order Integer null,
action_role varchar(255) null,
dl_name varchar(255) null,
is_active char null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint repo_access_users_pk primary key(repo_id));