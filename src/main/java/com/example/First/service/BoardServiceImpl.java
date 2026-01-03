package com.example.First.service;

import com.example.First.dto.BoardDto;
import com.example.First.entity.Board;
import com.example.First.entity.UserEntity;
import com.example.First.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class BoardServiceImpl{

    private final BoardRepository boardRepository;

//    public void save(BoardDto dto, UserEntity loginUser) {
//        Board board = Board.toSave(dto);
//        boardRepository.save(board);
//    }
    public Board save(BoardDto dto, UserEntity loginUser) {
        Board board = Board.builder()
                .title(dto.getTitle())
                .content(dto.getContent())
                .user(loginUser)
                .build();

        return boardRepository.save(board);
}


    public void update(Long id, BoardDto dto) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글 없음"));

        board.update(dto.getTitle(), dto.getContent());
    }

    public List<Board> findAll() {
        return boardRepository.findAll();
    }

    @Transactional
    public Board findbyId(Long id) {
        return boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글 없음"));
    }

    public void delete(Long id) {
        boardRepository.deleteById(id);
    }
}
