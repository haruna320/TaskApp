package com.example.taskapp.controller; // Controller用パッケージを指定する
import java.time.LocalDateTime; // 日時の型を読み込む
import java.util.List; // 課題のList型を読み込む

import org.springframework.format.annotation.DateTimeFormat; // 日付文字列の変換を指定する
import org.springframework.stereotype.Controller; // Controllerを登録する
import org.springframework.ui.Model; // HTMLへ値を渡すModelを読み込む
import org.springframework.web.bind.annotation.GetMapping; // GETのURLを定義する
import org.springframework.web.bind.annotation.PostMapping; // POSTのURLを定義する
import org.springframework.web.bind.annotation.RequestParam; // フォームの値を受け取る

import com.example.taskapp.dao.AssignmentDao; // DAOを読み込む
import com.example.taskapp.model.Assignment; // 課題モデルを読み込む
@Controller // ControllerとしてSpringに登録する
public class AssignmentController { // 課題管理用Controllerを定義する
    private final AssignmentDao dao; // DAOを保持する
    public AssignmentController(AssignmentDao dao) { // SpringからDAOを受け取る
        this.dao = dao; // DAOをフィールドに保存する
    } // コンストラクタを終了する
    @GetMapping("/assignments") // 一覧表示のGETリクエストを受け取る
    public String list(Model model) { // 課題一覧の表示処理を定義する
        List<Assignment> assignmentList = dao.getAssignments(); // DBから課題を取得する
        System.out.println("取得した課題数：" + assignmentList.size()); // 取得件数を表示する
        model.addAttribute("assignmentList", assignmentList); // 一覧をHTMLへ渡す
        return "assignment-list"; // 一覧画面を表示する
    } // listメソッドを終了する
    @GetMapping("/assignments/new") // 登録画面のGETリクエストを受け取る
    public String showForm() { // 課題登録画面の表示処理を定義する
        return "assignment-form"; // 登録フォームのHTMLを表示する
    } // showFormメソッドを終了する
    @PostMapping("/assignments") // 課題登録のPOSTリクエストを受け取る
    public String add(@RequestParam("courseName") String courseName, // 授業名を受け取る
                      @RequestParam("title") String title, // 課題名を受け取る
                      @RequestParam("description") String description, // 内容を受け取る
                      @RequestParam("deadline") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime deadline) { // 締切日時を受け取る
        int count = dao.addAssignment(courseName, title, description, deadline); // 課題をDBへ登録する
        System.out.println("登録件数：" + count); // 登録件数を表示する
        return "redirect:/assignments"; // 登録後は一覧へリダイレクトする
    } // addメソッドを終了する
    @PostMapping("/assignments/status") // 状態変更のPOSTリクエストを受け取る
    public String updateStatus(@RequestParam("id") int id, @RequestParam("submitted") boolean submitted) { // IDと変更後の状態を受け取る
        int count = dao.updateStatus(id, submitted); // 対象課題を更新する
        System.out.println("更新件数：" + count); // 更新件数を表示する
        return "redirect:/assignments"; // 一覧へリダイレクトする
    } // updateStatusメソッドを終了する
    @PostMapping("/assignments/delete") // 削除のPOSTリクエストを受け取る
    public String delete(@RequestParam("id") int id) { // 削除対象のIDを受け取る
        int count = dao.deleteAssignment(id); // DBから課題を削除する
        System.out.println("削除件数：" + count); // 削除件数を表示する
        return "redirect:/assignments"; // 一覧へリダイレクトする
    } // deleteメソッドを終了する
} // AssignmentControllerクラスを終了する