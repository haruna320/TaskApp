package com.example.taskapp.config; // セキュリティ設定のパッケージを指定する
import org.springframework.context.annotation.Bean; // Springにオブジェクトを登録するために読み込む
import org.springframework.context.annotation.Configuration; // 設定クラスの指定に使用する
import org.springframework.security.config.annotation.web.builders.HttpSecurity; // HTTPの認証設定を行う
import org.springframework.security.core.userdetails.UserDetailsService; // DBから認証ユーザを探す処理の型を読み込む
import org.springframework.security.core.userdetails.UsernameNotFoundException; // ユーザが見つからない場合の例外を読み込む
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // BCryptによるハッシュ化を使用する
import org.springframework.security.crypto.password.PasswordEncoder; // パスワード処理のインターフェースを使用する
import org.springframework.security.web.SecurityFilterChain; // URLの保護方法を設定する

import com.example.taskapp.dao.UserDao; // ユーザ検索用DAOを読み込む
import com.example.taskapp.model.User; // ユーザモデルを読み込む
@Configuration // Springの設定クラスとして登録する
public class SecurityConfig { // セキュリティ設定クラスを定義する
    @Bean // 戻り値をSpring管理のBeanにする
    public PasswordEncoder passwordEncoder() { // パスワード処理の方法を設定する
        return new BCryptPasswordEncoder(); // BCryptを使う
    } // passwordEncoderメソッドを終了する
    @Bean // ユーザ情報の取得方法をSpringに登録する
    public UserDetailsService userDetailsService(UserDao dao) { // UserDaoをSpringから受け取る
        return email -> { // 入力されたメールアドレスからユーザを検索する
            User user = dao.findByEmail(email); // DBからユーザを取得する
            if (user == null) { // ユーザが見つからない場合を調べる
                throw new UsernameNotFoundException("ユーザが見つかりません"); // 認証に使用できないことを通知する
            } // if文を終了する
            return org.springframework.security.core.userdetails.User // Spring Securityが使うユーザ情報を作成する
                .withUsername(user.getEmail()) // ログインIDをメールアドレスにする
                .password(user.getPassword()) // DBに保存したパスワードハッシュを設定する
                .roles("USER") // 通常ユーザの権限を設定する
                .build(); // 認証用ユーザ情報を完成させる
        }; // ラムダ式を終了する
    } // userDetailsServiceメソッドを終了する
    @Bean // HTTPアクセス制御設定をSpringに登録する
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { // URLごとの認証ルールを設定する
        http.authorizeHttpRequests(auth -> auth // URLへのアクセス条件を設定する
            .requestMatchers("/", "/hello", "/login", "/register", "/error").permitAll() // 認証不要のURLを設定する
            .anyRequest().authenticated() // その他のURLはログインを要求する
        ); // 認可設定を終了する
        http.formLogin(form -> form // ログインフォームの設定を開始する
            .loginPage("/login") // ログイン画面のURLを指定する
            .loginProcessingUrl("/login") // ログイン情報の送信先を指定する
            .usernameParameter("email") // ユーザ名の代わりにメールアドレスを受け取る
            .defaultSuccessUrl("/assignments", true) // ログイン成功後の画面を指定する
            .permitAll() // ログイン処理を未認証者にも許可する
        ); // フォームログイン設定を終了する
        http.logout(logout -> logout // ログアウトの設定を開始する
            .logoutUrl("/logout") // POSTでログアウト処理を受け付ける
            .logoutSuccessUrl("/login?logout") // ログアウト完了後の画面を指定する
            .permitAll() // ログアウトを許可する
        ); // ログアウト設定を終了する
        return http.build(); // 完成したセキュリティ設定を返す
    } // securityFilterChainメソッドを終了する
} // SecurityConfigクラスを終了する