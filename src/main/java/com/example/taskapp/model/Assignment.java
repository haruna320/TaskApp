package com.example.taskapp.model; // 課題モデルのパッケージを指定する
import java.time.LocalDateTime; // 日付と時刻を表すクラスを読み込む
public class Assignment { // 課題1件を表すクラスを定義する
    private int id; // 課題IDを保持する
    private String courseName; // 授業名を保持する
    private String title; // 課題名を保持する
    private String description; // 課題内容を保持する
    private LocalDateTime deadline; // 締切日時を保持する
    private boolean submitted; // 提出状態を保持する
    public Assignment(int id, String courseName, String title, String description, LocalDateTime deadline, boolean submitted) { // 全項目を初期化する
        this.id = id; // 課題IDを保存する
        this.courseName = courseName; // 授業名を保存する
        this.title = title; // 課題名を保存する
        this.description = description; // 課題内容を保存する
        this.deadline = deadline; // 締切日時を保存する
        this.submitted = submitted; // 提出状態を保存する
    } // コンストラクタを終了する
    public int getId() { return id; } // 課題IDを返す
    public String getCourseName() { return courseName; } // 授業名を返す
    public String getTitle() { return title; } // 課題名を返す
    public String getDescription() { return description; } // 課題内容を返す
    public LocalDateTime getDeadline() { return deadline; } // 締切日時を返す
    public boolean isSubmitted() { return submitted; } // 提出状態を返す
    public void setSubmitted(boolean submitted) { this.submitted = submitted; } // 提出状態を変更する
} // Assignmentクラスを終了する