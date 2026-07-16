package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;

@Controller
public class UserController {
    @Autowired private UserService userService;

    @GetMapping({"/", "/login"}) public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String login(String username, String password, HttpSession session, Model model) {
        User u = userService.login(username, password);
        if (u != null) { session.setAttribute("user", u); return "redirect:/index"; }
        model.addAttribute("error", "用户名或密码错误"); return "login";
    }

    @GetMapping("/register") public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String register(User user, Model model) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()
            || user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            model.addAttribute("error", "用户名和密码不能为空"); return "register";
        }
        if (!userService.register(user)) { model.addAttribute("error", "用户名已存在"); return "register"; }
        model.addAttribute("msg", "注册成功，请登录"); return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) { session.invalidate(); return "redirect:/login"; }

    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) return "redirect:/login";
        model.addAttribute("user", session.getAttribute("user")); return "index";
    }
}
