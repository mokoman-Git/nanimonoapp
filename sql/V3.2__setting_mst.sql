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