package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import service.UserService;

@Controller
public class UserController {
    private UserService userService = new UserService();

    // 跳转到注册页面（原有）
    @GetMapping("/user/register")
    public String register() {
        return "register";
    }

    // 处理注册提交（原有）
    @PostMapping("/user/register")
    public ModelAndView doRegister(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String email) {
        ModelAndView mav = new ModelAndView("index");
        String msg = userService.registerUser(username, password, email);
        mav.addObject("msg", msg);
        return mav;
    }

    // 新增：跳转到登录页面（匹配首页/login按钮）
    @GetMapping("/user/login")
    public String login() {
        return "login"; // 对应templates/login.html
    }

    // 新增：处理登录提交
    @PostMapping("/user/login")
    public ModelAndView doLogin(
            @RequestParam String email,
            @RequestParam String password) {
        ModelAndView mav = new ModelAndView("index");
        String msg = userService.loginUser(email, password);
        mav.addObject("msg", msg);
        return mav;
    }
}