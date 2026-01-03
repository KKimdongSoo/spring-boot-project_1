package com.example.First.controller;

import com.example.First.dto.BoardDto;
import com.example.First.dto.UserDto;
import com.example.First.entity.Board;
import com.example.First.entity.UserEntity;
import com.example.First.service.BoardServiceImpl;
import com.example.First.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Enumeration;
import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private final BoardServiceImpl boardService;

    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        // 로그인 세션
        UserEntity loginUser = (UserEntity) session.getAttribute("loginUser");
        model.addAttribute("loginUser", loginUser); // null이면 비로그인 상태

        // 게시글 목록
        List<Board> boards = boardService.findAll();
        model.addAttribute("boardList", boards);

        return "index";
    }

    @GetMapping("/users/join")
    public String joinForm(Model model) {
        model.addAttribute("userDto", new UserDto());
        return "users/joinForm";
    }

    @PostMapping("/users/join")
    public String join(UserDto dto) {
        userService.join(dto);
        return "redirect:/";
    }

    @GetMapping("/users/login")
    public String loginForm(Model model){
        model.addAttribute("userDto",new UserDto());
        return "users/loginForm";
    }

//    @PostMapping("/users/login")
//    public String login(@ModelAttribute UserDto userDto, HttpSession session) {
//        UserEntity loginUser = userService.login(userDto.getUserId(), userDto.getUserPass());
//
//        if (loginUser != null) {
//            session.setAttribute("loginUser", loginUser);
//            return "redirect:/";
//        } else {
//            return "users/loginForm";
//        }
//    }
    @PostMapping("/users/login")
    public String login(@RequestParam String userId, @RequestParam String userPass, Model model, HttpSession session) {
        try {
            UserEntity user = userService.login(userId, userPass);
//            UserEntity loginUser = (UserEntity) session.getAttribute("loginUser");
            session.setAttribute("loginUser",user);
//            model.addAttribute("userDto",new UserDto() );
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            model.addAttribute("userDto",new UserDto());
            model.addAttribute("errorMessage", e.getMessage());
            return "/users/loginForm";
//        } finally {
//            model.addAttribute("userDto",new UserDto());
        }
    }

    @GetMapping("/users/mypage")
    public String myPage(HttpSession session, Model model){
        UserEntity loginUser = (UserEntity) session.getAttribute("loginUser");
        log.info("로그인 사용자 세션: {}", loginUser);
        if (loginUser == null) {
            return "/users/login";
        } else {
            model.addAttribute("user", loginUser);
            return "/users/mypage";
        }
    }

    @PostMapping("/users/edit")
    public String updateUser(HttpSession session, @ModelAttribute UserDto dto){
        UserEntity loginUser = (UserEntity) session.getAttribute("loginUser");
        if(loginUser == null) return "redirect:/users/login";

        UserEntity updateUser = userService.mypageUpdate(loginUser.getUserId(), dto);

        session.setAttribute("loginUser", updateUser);

        return "redirect:/users/mypage";

    }

    @GetMapping("/users/edit")
    public String updateUserForm(HttpSession session, Model model) {
        UserEntity loginUser = (UserEntity) session.getAttribute("loginUser");
        if(loginUser == null) {
            return "/users/login";
        } else {
            model.addAttribute("user", loginUser);
            return "/users/editForm";
        }
    }

    @GetMapping("users/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
