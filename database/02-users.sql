USE taskdb; -- 対象のDBを選択する
CREATE TABLE users ( -- ユーザテーブルを作成する
    id INT AUTO_INCREMENT PRIMARY KEY, -- ユーザIDを自動採番する
    name VARCHAR(100) NOT NULL, -- ユーザ名を保存する
    email VARCHAR(255) NOT NULL UNIQUE, -- ログイン用メールアドレスの重複を禁止する
    password VARCHAR(255) NOT NULL -- パスワードのハッシュ値を保存する
); -- テーブル定義を終了する