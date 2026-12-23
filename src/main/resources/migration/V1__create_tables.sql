-- アイドルマスタの作成
create table idol_mst(
  idol_id bigint generated always as identity primary key,
  name varchar(100) not null,
  name_kana varchar(100) not null,
  last_name varchar(50) not null,
  first_name varchar(50) not null,
  last_name_kana varchar(50) not null,
  first_name_kana varchar(50) not null,
  age int,
  color varchar(50) not null,
  birthday date not null,
  is_retirement boolean not null
);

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
  created_at timestamptz not null default current_timestamp,
  updated_at timestamptz not null default current_timestamp,
  is_active boolean not null default false,
  is_deleted boolean not null default false
);

-- ロール / 権限
-- ロールに権限を持たせるためのテーブル（一つのロールが複数の権限を持てる）
create table role_permissions(
  role_id bigint not null references role_mst(role_id),
  permission_id bigint not null references permission_mst(permission_id),
  created_at timestamptz not null default current_timestamp,
  updated_at timestamptz not null default current_timestamp,
  primary key(role_id,permission_id)
);

-- ユーザー / ロール
-- ユーザーにロールを持たせるためのテーブル（ユーザーは複数のロールを持てる）
create table user_roles(
  user_id bigint not null references users(user_id),
  role_id bigint not null references role_mst(role_id),
  created_at timestamptz not null default current_timestamp,
  updated_at timestamptz not null default current_timestamp,
  primary key(user_id,role_id)
);

-- 推しテーブル
-- ユーザーは複数の推しを作れるようになる
create table user_favorite_idols(
  user_id bigint not null references users(user_id),
  idol_id bigint not null references idol_mst(idol_id),
  -- 複合主キーで「user_id」「idol_id」の二つのカラムで一意にしてる。
  primary key(user_id,idol_id)
);
