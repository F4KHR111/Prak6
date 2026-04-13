package com.example.praktikum6.controller;

import com.example.praktikum6.model.model;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
public class UserCntroller {

    // Data temporary (hilang kalau restart)
    private static final List<model> mahasiswaList = new ArrayList<>();
    private static int counter = 0;

    // (password = NIM)
    private final String NIM = "20230140064";
    private final String USERNAME = "admin";
    private final String PASSWORD = NIM;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {
        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            session.setAttribute("loggedIn", true);
            session.setAttribute("nim", NIM);
            return "redirect:/home";
        }
        return "redirect:/login";
    }

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {
        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/login";
        }
        model.addAttribute("mahasiswaList", mahasiswaList);
        model.addAttribute("nim", session.getAttribute("nim"));
        return "home";
    }

    @GetMapping("/form")
    public String formPage(Model model, HttpSession session) {
        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", new model());
        return "form";
    }

    @PostMapping("/input")
    public String inputData(@ModelAttribute model user, HttpSession session) {
        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/login";
        }
        counter++;
        user.setId((long) counter);
        mahasiswaList.add(user);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }
}