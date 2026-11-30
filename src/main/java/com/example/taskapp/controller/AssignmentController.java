package com.example.taskapp.controller; // Controller用パッケージを指定する
import java.time.LocalDateTime; // 日時を扱うクラスを読み込む
import java.util.ArrayList; // 可変長リストを読み込む
import java.util.List; // リストの型を読み込む

import org.springframework.stereotype.Controller; // Controllerを示すアノテーションを読み込む
import org.springframework.ui.Model; // HTMLへ値を渡すために読み込む
import org.springframework.web.bind.annotation.GetMapping; // GET処理のアノテーションを読み込む

import com.example.taskapp.model.Assignment; // 課題モデルを読み込む
@Controller // Spring MVCのControllerとして登録する
public class AssignmentController { // 課題一覧のControllerを定義する
    @GetMapping("/assignments") // 課題一覧のURLを指定する
    public String list(Model model) { // 課題一覧画面を表示する
        List<Assignment> assignmentList = new ArrayList<>(); // 課題のリストを作る
        assignmentList.add(new Assignment(1, "ソフトウェア工学", "設計課題", "画面の設計を行う", LocalDateTime.of(2026, 12, 1, 23, 59), false)); // 1件目を追加する
        assignmentList.add(new Assignment(2, "Java演習", "クラス設計", "クラス図を作成する", LocalDateTime.of(2026, 12, 5, 23, 59), true)); // 2件目を追加する
        assignmentList.add(new Assignment(3, "ソフトウェア工学", "テスト計画", "テスト項目を整理する", LocalDateTime.of(2026, 12, 10, 23, 59), false)); // 3件目を追加する
        model.addAttribute("assignmentList", assignmentList); // 課題リストを画面に渡す
        return "assignment-list"; // 課題一覧のテンプレートを表示する
    } // listメソッドを終了する
} // AssignmentControllerクラスを終了する