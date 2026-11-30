package com.example.taskapp.controller; // Controller用パッケージを指定する
import java.time.LocalDateTime; // 日時を扱うクラスを読み込む
import java.util.List; // List型を読み込む

import org.springframework.format.annotation.DateTimeFormat; // 日時の文字列を変換する
import org.springframework.security.core.Authentication; // ログイン中のユーザ名を取得する
import org.springframework.stereotype.Controller; // Spring MVCのControllerを登録する
import org.springframework.ui.Model; // 画面にデータを渡す
import org.springframework.web.bind.annotation.GetMapping; // GETを受け取る
import org.springframework.web.bind.annotation.PostMapping; // POSTを受け取る
import org.springframework.web.bind.annotation.RequestParam; // フォームデータを受け取る

import com.example.taskapp.dao.AssignmentDao; // 課題DAOを読み込む
import com.example.taskapp.dao.UserDao; // ユーザDAOを読み込む
import com.example.taskapp.model.Assignment; // 課題モデルを読み込む
import com.example.taskapp.model.User; // ユーザモデルを読み込む
@Controller // ControllerとしてSpringに登録する
public class AssignmentController { // 課題画面のControllerを定義する
    private final AssignmentDao dao; // 課題DAOを保持する
    private final UserDao userDao; // ユーザDAOを保持する
    public AssignmentController(AssignmentDao dao, UserDao userDao) { // Springから2つのDAOを受け取る
        this.dao = dao; // 課題DAOを保存する
        this.userDao = userDao; // ユーザDAOを保存する
    } // コンストラクタを終了する
    private int getUserId(Authentication authentication) { // ログイン中のユーザIDを調べる
        String email = authentication.getName(); // 認証情報からメールアドレスを取得する
        User user = userDao.findByEmail(email); // DBでユーザIDを調べる
        if (user == null) { // ユーザが存在するか確認する
            throw new IllegalStateException("ログイン中のユーザが存在しません"); // 操作を中止する
        } // if文を終了する
        return user.getId(); // ログイン中のユーザIDを返す
    } // getUserIdを終了する
    @GetMapping("/assignments") // 一覧表示のGETを受け取る
    public String list(Model model, Authentication authentication) { // Modelと認証情報を受け取る
        int userId = getUserId(authentication); // ログインユーザIDを取得する
        List<Assignment> assignmentList = dao.getAssignments(userId); // 自分の課題だけ取得する
        System.out.println("取得した課題数：" + assignmentList.size()); // 課題数をコンソールに表示する
        model.addAttribute("assignmentList", assignmentList); // HTMLへ課題一覧を渡す
        return "assignment-list"; // 課題一覧のHTMLを表示する
    } // listメソッドを終了する
    @GetMapping("/assignments/new") // 課題登録画面を表示するGETを受け取る
    public String showForm() { // 新規課題のフォームを表示する
        return "assignment-form"; // 登録画面を返す
    } // showFormを終了する
    @PostMapping("/assignments") // 課題を登録するPOSTを受け取る
    public String add(@RequestParam("courseName") String courseName, // 授業名を受け取る
                      @RequestParam("title") String title, // 課題名を受け取る
                      @RequestParam("description") String description, // 内容を受け取る
                      @RequestParam("deadline") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime deadline, // 締切を受け取る
                      Authentication authentication) { // ログイン中の認証情報を受け取る
        int userId = getUserId(authentication); // 所有者のユーザIDを取得する
        int count = dao.addAssignment(userId, courseName, title, description, deadline); // 自分の課題として登録する
        System.out.println("登録件数：" + count); // 登録件数を出力する
        return "redirect:/assignments"; // 一覧画面に戻る
    } // addを終了する
    @PostMapping("/assignments/status") // 状態変更のPOSTを受け取る
    public String updateStatus(@RequestParam("id") int id, // 対象課題IDを受け取る
                               @RequestParam("submitted") boolean submitted, // 更新後の状態を受け取る
                               Authentication authentication) { // ログイン情報を受け取る
        int userId = getUserId(authentication); // 本人のユーザIDを取得する
        int count = dao.updateStatus(id, userId, submitted); // 自分の課題だけ更新する
        System.out.println("更新件数：" + count); // 更新結果を表示する
        return "redirect:/assignments"; // 一覧へ戻る
    } // updateStatusを終了する
    @PostMapping("/assignments/delete") // 削除のPOSTを受け取る
    public String delete(@RequestParam("id") int id, Authentication authentication) { // 対象IDとログイン情報を受け取る
        int userId = getUserId(authentication); // 本人のユーザIDを取得する
        int count = dao.deleteAssignment(id, userId); // 自分の課題だけ削除する
        System.out.println("削除件数：" + count); // 削除結果を表示する
        return "redirect:/assignments"; // 一覧へ戻る
    } // deleteを終了する
} // AssignmentControllerクラスを終了する