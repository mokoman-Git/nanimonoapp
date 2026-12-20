-- ロールマスタ
create table role_mst(
  role_id bigint generated always as identity primary key,
  role_code varchar(50) not null unique,
  role_name varchar(100) not null,
  created_at timestamptz not null default current_timestamp,
  updated_at timestamptz not null default current_timestamp
);

-- 権限マスタ
create table permission_mst(
  permission_id bigint generated always as identity primary key,
  permission_code varchar(50) not null unique,
  permission_name varchar(100) not null,
  created_at timestamptz not null default current_timestamp,
  updated_at timestamptz not null default current_timestamp
);

-- ユーザーテーブル
create table users(
  user_id bigint generated always as identity primary key,
  email TEXT not null unique,
  password_hash TEXT not null,
  display_name varchar(100) not null unique,
  name varchar(100) not null,
  age int not null,
  role_id bigint references role_mst(role_id),
  created_at timestamptz not null default current_timestamp,
  updated_at timestamptz not null default current_timestamp,
  is_active boolean not null default false,
  is_deleted boolean not null default false
);

-- ロール・権限 中間マスタ
create table role_permission_mst(
  user_id bigint not null references users(user_id),
  role_id bigint not null references role_mst(role_id),
  permission_id bigint not null references permission_mst(permission_id),
  created_at timestamptz not null default current_timestamp,
  updated_at timestamptz not null default current_timestamp,
  primary key(user_id,role_id,permission_id)
);

-- 推しテーブル
create table user_favorite_idols(
  user_id bigint not null references users(user_id),
  idol_id bigint not null references idol_mst(idol_id),
  -- 複合主キーで「user_id」「idol_id」の二つのカラムで一意にしてる。
  primary key(user_id,idol_id)
);