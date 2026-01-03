package com.example.First.entity;

import com.example.First.dto.BoardDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_board")
@EntityListeners(AuditingEntityListener.class)
public class Board extends baseEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column
        private String title;

        @Column
        private String content;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "userId")
        private UserEntity user;

//        public static Board toSave(BoardDto boardDto, UserEntity loginUser) {
//                Board board = new Board();
//                board.title = boardDto.getTitle();
//                board.content = boardDto.getContent();
//                board.user = loginUser;
//                return board;
//        }

        public void update(String title, String content) {
                if (title != null && !title.isBlank()) {
                        this.title = title;
                }
                if (content != null && !content.isBlank()) {
                        this.content = content;
                }
        }
}
