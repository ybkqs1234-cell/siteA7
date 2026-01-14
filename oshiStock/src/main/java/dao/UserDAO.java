package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import entity.User;

// 用户数据访问层（无报错版本）
public class UserDAO {
    private static List<User> userList = new ArrayList<>();
    private static Long autoId = 1L;

    // 新增用户
    public void addUser(User user) {
        user.setId(autoId++);
        userList.add(user);
    }

    // 根据邮箱+密码查询用户
    public Optional<User> findUserByEmailAndPwd(String email, String password) {
        return userList.stream()
                .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
                .findFirst();
    }

    // 根据用户ID查询用户
    public Optional<User> findUserById(Long userId) {
        return userList.stream().filter(u -> u.getId().equals(userId)).findFirst();
    }
}