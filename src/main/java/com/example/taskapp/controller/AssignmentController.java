package com.example.taskapp.controller; // Controller用パッケージを指定する
import java.util.List; // 課題一覧のList型を読み込む

import org.springframework.stereotype.Controller; // Controllerとして登録する
import org.springframework.ui.Model; // Modelを読み込む
import org.springframework.web.bind.annotation.GetMapping; // GETのURLを指定する

import com.example.taskapp.dao.AssignmentDao; // DAOを読み込む
import com.example.taskapp.model.Assignment; // 課題モデルを読み込む
@Controller // SpringのControllerとして登録する
public class AssignmentController { // 課題画面を扱うControllerを定義する
    private final AssignmentDao dao; // DAOを保持する
    public AssignmentController(AssignmentDao dao) { // SpringからDAOを受け取る
        this.dao = dao; // DAOをフィールドに保存する
    } // コンストラクタを終了する
    @GetMapping("/assignments") // 課題一覧を表示するURLを指定する
    public String list(Model model) { // 課題一覧を取得して表示する
        List<Assignment> assignmentList = dao.getAssignments(); // DBから課題一覧を取得する
        System.out.println("取得した課題数：" + assignmentList.size()); // コンソールに件数を表示する
        model.addAttribute("assignmentList", assignmentList); // HTMLに課題リストを渡す
        return "assignment-list"; // 課題一覧のHTMLを表示する
    } // listメソッドを終了する
} // AssignmentControllerクラスを終了する