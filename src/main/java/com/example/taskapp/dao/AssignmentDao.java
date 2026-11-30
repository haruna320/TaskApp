package com.example.taskapp.dao; // DAO用パッケージを指定する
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
} // AssignmentDaoクラスを終了する