package com.example.taskapp.controller; // Controller用パッケージを指定する
import java.nio.charset.StandardCharsets; // UTF-8のバイト数を調べるために読み込む
import java.util.Locale; // 小文字変換のロケールを指定するために読み込む

import org.springframework.dao.DuplicateKeyException; // 重複メールの例外処理に使用する
import org.springframework.security.crypto.password.PasswordEncoder; // パスワードをハッシュ化する
import org.springframework.stereotype.Controller; // Controllerとして登録する
import org.springframework.ui.Model; // HTMLへエラーを渡す
import org.springframework.web.bind.annotation.GetMapping; // GETのURLを指定する
import org.springframework.web.bind.annotation.PostMapping; // POSTのURLを指定する
import org.springframework.web.bind.annotation.RequestParam; // フォーム入力を取得する

import com.example.taskapp.dao.UserDao; // ユーザ用DAOを読み込む
@Controller // Spring MVCのControllerとして登録する
public class UserController { // ユーザ管理用Controllerを定義する
    private final UserDao dao; // DAOを保持する
    private final PasswordEncoder passwordEncoder; // ハッシュ化オブジェクトを保持する
    public UserController(UserDao dao, PasswordEncoder passwordEncoder) { // Springから必要なオブジェクトを受け取る
        this.dao = dao; // DAOを保存する
        this.passwordEncoder = passwordEncoder; // PasswordEncoderを保存する
    } // コンストラクタを終了する
    @GetMapping("/login") // ログイン画面のURLを指定する
    public String login() { // ログイン画面を表示する
        return "login"; // login.htmlを表示する
    } // loginメソッドを終了する
    @GetMapping("/register") // ユーザ登録画面のURLを指定する
    public String showRegister() { // 登録画面を表示する
        return "user-register"; // user-register.htmlを表示する
    } // showRegisterメソッドを終了する
    @PostMapping("/register") // ユーザ登録のPOSTを受け取る
    public String register(@RequestParam("name") String name, // 氏名を受け取る
                           @RequestParam("email") String email, // メールアドレスを受け取る
                           @RequestParam("password") String password, // パスワードを受け取る
                           @RequestParam("confirmPassword") String confirmPassword, // 確認用パスワードを受け取る
                           Model model) { // エラー表示用Modelを受け取る
        name = name.trim(); // 名前の空白を除去する
        email = email.trim().toLowerCase(Locale.ROOT); // メールアドレスを小文字にする
        if (name.isEmpty() || name.length() > 100 || email.isEmpty() || email.length() > 255 || !email.contains("@")) { // 入力の形式を簡単に検証する
            model.addAttribute("error", "名前またはメールアドレスが正しくありません"); // エラーをModelに登録する
            return "user-register"; // 登録画面を再表示する
        } // if文を終了する
        if (password.length() < 8 || password.getBytes(StandardCharsets.UTF_8).length > 72) { // 8文字以上・UTF-8で72バイト以内か調べる
            model.addAttribute("error", "パスワードは8文字以上，72バイト以内にしてください"); // 入力エラーを設定する
            return "user-register"; // 登録画面を再表示する
        } // if文を終了する
        if (!password.equals(confirmPassword)) { // 確認用パスワードと一致するか調べる
            model.addAttribute("error", "パスワードが一致しません"); // エラーをModelへ設定する
            return "user-register"; // 登録画面を再表示する
        } // if文を終了する
        if (dao.findByEmail(email) != null) { // 同じメールアドレスが存在するか調べる
            model.addAttribute("error", "既に登録されているメールアドレスです"); // 重複エラーを表示する
            return "user-register"; // 登録画面を再表示する
        } // if文を終了する
        String encodedPassword = passwordEncoder.encode(password); // BCryptでハッシュ化する
        try { // 同時登録による重複にも対応する
            dao.addUser(name, email, encodedPassword); // 新しいユーザを登録する
        } catch (DuplicateKeyException e) { // 重複登録の例外を処理する
            model.addAttribute("error", "既に登録されているメールアドレスです"); // 重複メッセージを設定する
            return "user-register"; // 登録画面を再表示する
        } // try-catchを終了する
        return "redirect:/login?registered"; // 登録後はログイン画面へ移動する
    } // registerメソッドを終了する
} // UserControllerクラスを終了する