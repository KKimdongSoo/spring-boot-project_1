package com.example.First.entity;

import com.example.First.dto.UserDto;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "tb_user")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity extends baseEntity{

    @Id
    private String userId;

    @Column(nullable = false)
    private String userPass;

    @Column
    private String userNick;

}
