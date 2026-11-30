package com.example.taskapp.dao; // DAO用パッケージを指定する
import java.time.LocalDateTime; // 締切日時の型を読み込む
import java.util.List; // List型を読み込む

import org.springframework.jdbc.core.JdbcTemplate; // SQLを実行するクラスを読み込む
import org.springframework.stereotype.Repository; // DAOをSpringへ登録する

import com.example.taskapp.model.Assignment; // 課題モデルを読み込む
@Repository // Spring管理のDAOにする
public class AssignmentDao { // 課題用DAOを定義する
    private final JdbcTemplate jdbcTemplate; // DB操作用オブジェクトを保持する
    public AssignmentDao(JdbcTemplate jdbcTemplate) { // SpringからJdbcTemplateを受け取る
        this.jdbcTemplate = jdbcTemplate; // 受け取ったオブジェクトを保存する
    } // コンストラクタを終了する
    public List<Assignment> getAssignments(int userId) { // 指定ユーザの課題だけを取得する
        String sql = "SELECT * FROM assignments WHERE user_id = ? ORDER BY deadline"; // 所有者IDで検索するSQLを定義する
        return jdbcTemplate.query(sql, (rs, rowNum) -> { // DBの各行を課題に変換する
            return new Assignment( // 課題オブジェクトを作成する
                rs.getInt("id"), // 課題IDを取得する
                rs.getString("course_name"), // 授業名を取得する
                rs.getString("title"), // 課題名を取得する
                rs.getString("description"), // 内容を取得する
                rs.getTimestamp("deadline").toLocalDateTime(), // 締切を取得する
                rs.getBoolean("submitted") // 提出状態を取得する
            ); // 課題生成を終了する
        }, userId); // SQLの?に所有者IDを設定する
    } // getAssignmentsを終了する
    public int addAssignment(int userId, String courseName, String title, String description, LocalDateTime deadline) { // 所有者付きで課題を登録する
        String sql = "INSERT INTO assignments (user_id,course_name,title,description,deadline,submitted) VALUES (?,?,?,?,?,FALSE)"; // 所有者も登録するSQLを定義する
        return jdbcTemplate.update(sql, userId, courseName, title, description, deadline); // SQLを実行して登録件数を返す
    } // addAssignmentを終了する
    public int updateStatus(int id, int userId, boolean submitted) { // 所有者を条件にして提出状態を変更する
        String sql = "UPDATE assignments SET submitted = ? WHERE id = ? AND user_id = ?"; // 課題IDと所有者IDを両方確認する
        return jdbcTemplate.update(sql, submitted, id, userId); // 一致した課題だけ更新する
    } // updateStatusを終了する
    public int deleteAssignment(int id, int userId) { // 所有者を条件にして課題を削除する
        String sql = "DELETE FROM assignments WHERE id = ? AND user_id = ?"; // 課題IDと所有者IDを両方確認する
        return jdbcTemplate.update(sql, id, userId); // 一致した課題だけ削除する
    } // deleteAssignmentを終了する
} // AssignmentDaoクラスを終了する