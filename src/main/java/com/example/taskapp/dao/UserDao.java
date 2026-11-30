package com.example.taskapp.dao; // DAO用パッケージを指定する
import java.util.List; // 検索結果をListで扱う

import org.springframework.jdbc.core.JdbcTemplate; // SQLを実行するクラスを読み込む
import org.springframework.stereotype.Repository; // SpringにDAOを登録する

import com.example.taskapp.model.User; // ユーザモデルを読み込む
@Repository // Spring管理のDAOとして登録する
public class UserDao { // ユーザ用DAOを定義する
    private final JdbcTemplate jdbcTemplate; // DB操作用のオブジェクトを保持する
    public UserDao(JdbcTemplate jdbcTemplate) { // SpringからJdbcTemplateを受け取る
        this.jdbcTemplate = jdbcTemplate; // 受け取ったものを保持する
    } // コンストラクタを終了する
    public User findByEmail(String email) { // メールアドレスでユーザを探す
        String sql = "SELECT * FROM users WHERE email = ?"; // 条件付き検索SQLを定義する
        List<User> list = jdbcTemplate.query(sql, (rs, rowNum) -> { // 検索結果の行をユーザオブジェクトに変換する
            return new User(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("password")); // 1行をUserにする
        }, email); // ?にメールアドレスを設定する
        if (list.isEmpty()) { // 該当するユーザがないか調べる
            return null; // 見つからなければnullを返す
        } // if文を終了する
        return list.get(0); // 一致したユーザを返す
    } // findByEmailを終了する
    public int addUser(String name, String email, String password) { // ユーザを追加する
        String sql = "INSERT INTO users (name,email,password) VALUES (?,?,?)"; // 登録SQLを定義する
        return jdbcTemplate.update(sql, name, email, password); // パラメータを設定して登録する
    } // addUserを終了する
    public int updateUser(int id, String name, String email, String password) { // 指定ユーザの登録情報を変更する
        String sql = "UPDATE users SET name = ?, email = ?, password = ? WHERE id = ?"; // IDで更新対象を絞る
        return jdbcTemplate.update(sql, name, email, password, id); // 更新して件数を返す
    } // updateUserメソッドを終了する
} // UserDaoクラスを終了する