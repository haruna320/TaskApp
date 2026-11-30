package com.example.taskapp.dao; // DAO用パッケージを指定する
import java.time.LocalDateTime; // 締切日時を扱うクラスを読み込む
import java.util.List; // List型を読み込む

import org.springframework.jdbc.core.JdbcTemplate; // SQL実行用クラスを読み込む
import org.springframework.stereotype.Repository; // DAOをSpringの管理対象に登録する

import com.example.taskapp.model.Assignment; // 課題モデルを読み込む
@Repository // Springの管理するDAOとして登録する
public class AssignmentDao { // 課題用DAOを定義する
    private final JdbcTemplate jdbcTemplate; // SQLを実行するオブジェクトを保持する
    public AssignmentDao(JdbcTemplate jdbcTemplate) { // コンストラクタでJdbcTemplateを受け取る
        this.jdbcTemplate = jdbcTemplate; // 受け取ったオブジェクトを保存する
    } // コンストラクタを終了する
    public List<Assignment> getAssignments() { // 課題一覧をDBから取得する
        String sql = "SELECT * FROM assignments ORDER BY deadline"; // 締切順に検索するSQLを設定する
        return jdbcTemplate.query(sql, (rs, rowNum) -> { // 検索した各行を課題オブジェクトに変換する
            return new Assignment( // 課題オブジェクトを生成する
                rs.getInt("id"), // IDを取得する
                rs.getString("course_name"), // 授業名を取得する
                rs.getString("title"), // 課題名を取得する
                rs.getString("description"), // 内容を取得する
                rs.getTimestamp("deadline").toLocalDateTime(), // 締切を取得する
                rs.getBoolean("submitted") // 提出状態を取得する
            ); // 課題オブジェクトの生成を終了する
        }); // queryメソッドの呼び出しを終了する
    } // getAssignmentsメソッドを終了する
    public int addAssignment(String courseName, String title, String description, LocalDateTime deadline) { // 新しい課題を登録する
        String sql = "INSERT INTO assignments (course_name,title,description,deadline,submitted) VALUES (?,?,?,?,FALSE)"; // 登録用SQLを定義する
        return jdbcTemplate.update(sql, courseName, title, description, deadline); // SQLの?に値を設定してINSERTを実行する
    } // addAssignmentメソッドを終了する
    public int updateStatus(int id, boolean submitted) { // 課題の提出状態を変更する
        String sql = "UPDATE assignments SET submitted = ? WHERE id = ?"; // IDを指定した更新SQLを定義する
        return jdbcTemplate.update(sql, submitted, id); // 状態を更新して件数を返す
    } // updateStatusメソッドを終了する
    public int deleteAssignment(int id) { // 課題を削除するメソッドを定義する
        String sql = "DELETE FROM assignments WHERE id = ?"; // IDを指定して削除するSQLを定義する
        return jdbcTemplate.update(sql, id); // 課題を削除して件数を返す
    } // deleteAssignmentメソッドを終了する
} // AssignmentDaoクラスを終了する