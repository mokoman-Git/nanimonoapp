create table news_table(
  news_id bigint generated always as identity primary key,
  user_id bigint not null references users(id),
  title varchar(100) not null,
  content varchar(500) not null,
  thumbnail_url TEXT,
  publish_at timestamptz default current_timestamp not null,
  updated_at timestamptz default current_timestamp not null,
  is_deleted boolean default false not null
)
