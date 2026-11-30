CREATE DATABASE taskdb; -- アプリ用データベースを作成する
USE taskdb; -- 操作対象のDBを選択する
CREATE TABLE assignments ( -- 課題テーブルを定義する
    id INT AUTO_INCREMENT PRIMARY KEY, -- 課題IDを自動採番する
    course_name VARCHAR(100) NOT NULL, -- 授業名を保存する
    title VARCHAR(200) NOT NULL, -- 課題名を保存する
    description TEXT, -- 課題内容を保存する
    deadline DATETIME NOT NULL, -- 締切日時を保存する
    submitted BOOLEAN NOT NULL DEFAULT FALSE -- 提出状態を保存する
); -- テーブル定義を終了する
INSERT INTO assignments (course_name,title,description,deadline,submitted) VALUES -- サンプル課題を登録する
('ソフトウェア工学','設計課題','画面の設計を行う','2026-12-01 23:59:00',FALSE), -- 課題1を追加する
('Java演習','クラス設計','クラス図を作成する','2026-12-05 23:59:00',TRUE), -- 課題2を追加する
('ソフトウェア工学','テスト計画','テスト項目を整理する','2026-12-10 23:59:00',FALSE); -- 課題3を追加する
CREATE USER 'taskuser'@'localhost' IDENTIFIED BY 'taskpass'; -- 教材用のDBアカウントを作成する
GRANT SELECT, INSERT, UPDATE, DELETE ON taskdb.* TO 'taskuser'@'localhost'; -- データ操作の権限のみを付ける