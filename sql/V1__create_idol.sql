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