package com.example.First.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BoardDto {

    private Long id;

    private String title;

    private String content;

    private LocalDateTime createAt;

    private LocalDateTime updatedAt;
}
