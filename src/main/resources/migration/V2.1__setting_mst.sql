-- アイドルマスタの設定
insert into idol_mst(
  name,
  name_kana,
  last_name,
  first_name,
  last_name_kana,
  first_name_kana,
  age,
  color,
  birthday,
  is_retirement)
values
('眠岸プリン','ネギシプリン','眠岸','プリン','ネギシ','プリン',25,'黄色','2001-01-16',false),
('柊真ミフユ','トウマミフユ','柊真','ミフユ','トウマ','ミフユ',23,'青色','2003-02-08',false),
('輪廻ねる','リンネネル','輪廻','ねる','リンネ','ネル',null,'水色','2000-02-20',false),
('朝比奈ろん','アサヒナロン','朝比奈','ろん','アサヒナ','ロン',null,'黄色','2000-03-21',false),
('紫苑りんか','シオンリンカ','紫苑','りんか','シオン','リンカ',null,'黄色','2000-09-04',false),
('ひなたゆま','ヒナタユマ','ひなた','ゆま','ヒナタ','ユマ',null,'黄色','2000-09-30',false);

-- 権限マスタの設定
insert into permission_mst(
  permission_code,
  permission_name
)
values
('001','IDOL_READ'),
('002','IDOL_CREATE'),
('003','IDOL_UPDATE'),
('004','IDOL_DELETE'),
('005','USER_READ'),
('006','USER_MANAGE');

-- ロールマスタの設定
insert into role_mst(
  role_code,
  role_name
)
values
('001','ADMIN'),
('002','USER'),
('003','FANCLUB_MEMBER');
