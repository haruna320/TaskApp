package com.example.taskapp.model; // ユーザモデルのパッケージを指定する
public class User { // ユーザ1件を表すクラスを定義する
    private int id; // ユーザIDを保持する
    private String name; // ユーザ名を保持する
    private String email; // メールアドレスを保持する
    private String password; // ハッシュ化済みパスワードを保持する
    public User(int id, String name, String email, String password) { // 全項目を受け取って初期化する
        this.id = id; // IDを保存する
        this.name = name; // 名前を保存する
        this.email = email; // メールアドレスを保存する
        this.password = password; // ハッシュ化済みパスワードを保存する
    } // コンストラクタを終了する
    public int getId() { return id; } // ユーザIDを返す
    public String getName() { return name; } // ユーザ名を返す
    public String getEmail() { return email; } // メールアドレスを返す
    public String getPassword() { return password; } // ハッシュ値を返す
} // Userクラスを終了する