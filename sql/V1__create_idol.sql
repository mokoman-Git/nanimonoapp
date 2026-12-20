-- アイドルマスタの作成

create table idol_mst(
  idol_id bigint generated always as identity primary key,
  name varchar(100) not null,
  age int,
  birthday date not null,
  is_retirement boolean not null
);