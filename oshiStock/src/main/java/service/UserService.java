package service;

import java.util.Optional;

import dao.UserDAO;
import entity.User;

// 用户服务层（完整可运行）
public class UserService {
    // 实例化DAO层
    private UserDAO userDAO = new UserDAO();

    // 用户注册（含邮箱校验）
    public String registerUser(String username, String password, String email) {
        // 检查邮箱是否已注册
        Optional<User> existUser = userDAO.findUserByEmailAndPwd(email, password);
        if (existUser.isPresent()) {
            return "エラー：このメールアドレスは既に登録されています！（错误：该邮箱已注册）";
        }
        // 新增用户
        User newUser = new User(username, password, email);
        userDAO.addUser(newUser);
        return "登録成功！ユーザーID：" + newUser.getId() + " メール：" + email;
    }

    // 可选：用户登录方法
    public String loginUser(String email, String password) {
        Optional<User> user = userDAO.findUserByEmailAndPwd(email, password);
        if (user.isPresent()) {
            return "ログイン成功！欢迎您：" + user.get().getUsername();
        } else {
            return "ログイン失敗：メールまたはパスワードが間違っています（登录失败：邮箱或密码错误）";
        }
    }
}