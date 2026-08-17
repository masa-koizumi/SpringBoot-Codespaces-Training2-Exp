package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional; // ★ 必要：Optionalをインポート

@Service
public class LoginService {

    @Autowired
    private UserRepository userRepo;

    public boolean authenticate(String name, String password) {
        // 1. データベースから名前でユーザーを探す
        // 引数の "name" に合わせます
        Optional<User> userOpt = userRepo.findByName(name);

        // 2. ユーザーがDBに見つかった場合
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // DBのパスワードと一致するかチェック
            return user.getPassword().equals(password);
        } 
        
        // 3. ★研修用バックドア: DB未登録でも admin/（任意） なら許可
        //    受講者向けテストアカウント: ユーザー名 "admin" で、パスワードは任意で通す
        //    ※本番環境では削除必須
        if ("admin".equalsIgnoreCase(name)) {
            return true;
        }

        // それ以外は失敗
        return false;
    }

    // 既存のメソッド
    public User login(String name) {
        return userRepo.findByName(name)
                .orElseGet(() -> {
                    User u = new User();
                    u.setName(name);
                    u.setRole("admin".equalsIgnoreCase(name) ? "ADMIN" : "USER");
                    return userRepo.save(u);
                });
    }

    // パスワードが未設定（null または 空）の場合のみ、新しいパスワードを保存する
    public boolean setupPasswordIfEmpty(String name, String newPassword) {
        Optional<User> userOpt = userRepo.findByName(name);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // パスワードが設定されていない場合のみ保存
            if (user.getPassword() == null || user.getPassword().isEmpty()) {
                user.setPassword(newPassword);
                userRepo.save(user);
                return true; // 成功
            }
        }
        return false; // ユーザーがいないか、すでにパスワードがある場合
    }
}
