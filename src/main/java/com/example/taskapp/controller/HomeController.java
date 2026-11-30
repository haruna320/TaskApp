package com.example.taskapp.controller; // Controller用パッケージを指定する
import org.springframework.stereotype.Controller; // Controllerアノテーションを読み込む
import org.springframework.ui.Model; // HTMLへ値を渡すModelを読み込む
import org.springframework.web.bind.annotation.GetMapping; // GET処理のアノテーションを読み込む
import org.springframework.web.bind.annotation.PostMapping; // POST処理のアノテーションを読み込む
import org.springframework.web.bind.annotation.RequestParam; // フォームの入力値を受け取る
@Controller // Springが管理するControllerであることを示す
public class HomeController { // トップページのControllerを定義する
    @GetMapping("/") // トップページへのGETリクエストを受け取る
    public String home() { // トップページ表示メソッドを定義する
        return "home"; // templates/home.htmlを表示する
    } // homeメソッドを終了する
    @PostMapping("/hello") // フォームからのPOSTリクエストを受け取る
    public String hello(@RequestParam("name") String name, Model model) { // 名前とModelを受け取る
        System.out.println("入力された名前：" + name); // Eclipseのコンソールに入力内容を表示する
        model.addAttribute("name", name); // HTMLへ渡す値にnameという名前を付ける
        return "result"; // templates/result.htmlを表示する
    } // helloメソッドを終了する
} // HomeControllerクラスを終了する