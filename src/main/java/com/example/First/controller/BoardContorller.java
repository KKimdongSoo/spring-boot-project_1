package com.example.First.controller;

import com.example.First.dto.BoardDto;
import com.example.First.entity.Board;
import com.example.First.entity.UserEntity;
import com.example.First.service.BoardServiceImpl;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BoardContorller {

    private final BoardServiceImpl boardService;

//    @GetMapping("/")
//    public String Home(Model model) {
//        List<Board> boards = boardService.findAll();
//        model.addAttribute("boardList", boards);
//        return "index";
//    }

    @GetMapping("/board/write")
    public String boardInsert(Model model) {
        model.addAttribute("BoardDto", new BoardDto());
        return "/board/writeForm";
    }

    @PostMapping("/board")
    public String boardInsert(@ModelAttribute BoardDto boardDto, HttpSession session) {
        UserEntity loinUser = (UserEntity) session.getAttribute("loginUser");
        if(loinUser == null) {
            return "redirect:/users/login";
        } else {
            boardService.save(boardDto, loinUser);
            return "redirect:/";
        }
    }

    @GetMapping("/board/updateForm/{id}")
    public String updateForm(@PathVariable Long id, Model model) {
        Board board = boardService.findbyId(id);
        model.addAttribute("board", board);
        return "/board/updateForm";
    }

    @PostMapping("/board/update/{id}")
    public String update(@PathVariable Long id, BoardDto dto) {
        System.out.println("title = [" + dto.getTitle() + "]");
        System.out.println("content = [" + dto.getContent() + "]");
        boardService.update(id, dto);
        return "redirect:/";
    }

    @PostMapping("/board/delete/{id}")
    public String delete(@PathVariable Long id) {
        boardService.delete(id);
        return "redirect:/";
    }

    @GetMapping("/board/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Board board = boardService.findbyId(id);
        model.addAttribute("board", board);
        return "/board/detail";
    }


}
