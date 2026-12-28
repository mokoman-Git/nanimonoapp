```mermaid
erDiagram
  idol_mst ||--o{ user_favorite_idols : ""
  permission_mst ||--o{ role_permissions : ""
  role_mst ||--o{ role_permissions : ""
  role_mst ||--o{ user_roles : ""
  users ||--o{ user_favorite_idols : ""
  users ||--o{ user_roles : ""
  news }o--|| users : ""

  idol_mst{
    bigint idol_id PK "アイドルID"
    varchar(100) name "氏名"
    varchar(100) name_kana "氏名カナ"
    varchar(50) last_name "姓"
    varchar(50) first_name "名"
    varchar(50) last_name_kana "セイ"
    varchar(50) first_name_kana "メイ"
    int age "年齢"
    varchar(50) color "色"
    date birthday "誕生日"
    boolean is_retirement "引退フラグ"
  }

  permission_mst{
    bigint permission_id PK "権限ID"
    varchar(50) permission_code UK "権限コード"
    varchar(100) permission_name "権限名"
    timestamptz created_at "作成日"
    timestamptz updated_at "更新日"
  }

  role_mst{
    bigint role_id PK "ロールID"
    varchar(50) role_code UK "ロールコード"
    varchar(100) role_name "ロール名"
    timestamptz created_at "作成日"
    timestamptz updated_at "更新日"
  }

  role_permissions{
    bigint role_id PK,FK "ロールID"
    bigint permission_id PK,FK "権限ID"
    timestamptz created_at "作成日"
    timestamptz updated_at "更新日"
  }

  user_roles{
    bigint id PK,FK "ユーザーID"
    bigint role_id PK,FK "ロールID"
    timestamptz created_at "作成日"
    timestamptz updated_at "更新日"
  }

  users{
    bigint id PK "ID"
    varchar(30) user_id UK "ユーザーID"
    text email UK "メールアドレス"
    text password_hash "パスワード"
    varchar(100) display_name UK "表示名"
	  varchar(100) name "氏名"
	  int age "年齢"
    timestamptz created_at "作成日"
    timestamptz updated_at "更新日"
	  bool is_active "稼働フラグ"
	　bool is_deleted "削除フラグ"
  }

  user_favorite_idols{
    bigint id PK,FK "ユーザーID"
    bigint idol_id PK,FK "アイドルID"
  }

  news{
    bigint news_id PK "ニュースID"
    bigint user_id FK "ユーザーID"
    varchar(100) title "タイトル"
    varchar(500) content "コンテンツ"
    text thumbnail_url "サムネイルURL"
    timestamptz publish_at "投稿日"
    timestamptz updated_at "更新日"
    boolean is_deleted "削除フラグ"
  }
```