package com.example.First.service;

import com.example.First.dto.UserDto;
import com.example.First.entity.UserEntity;
import com.example.First.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserEntity join(UserDto userDto) {
        UserEntity userEntity = UserEntity.builder()
                .userId(userDto.getUserId())
                .userPass(userDto.getUserPass())
                .userNick(userDto.getUserNick())
                .build();
        return userRepository.save(userEntity);
    }

    public UserEntity login(String userId, String userPass) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(()->new IllegalArgumentException("존재하지 않는 사용자 ID"));

        if (!user.getUserPass().equals(userPass)) {
            throw  new IllegalArgumentException("비밀번호가 틀렸습니다.");
        } else {
            return user;
        }
    }

    public UserEntity mypageUpdate(String userId, UserDto dto) {
        UserEntity userEntity = userRepository.findById((userId))
                .orElseThrow(()-> new IllegalArgumentException("회원이 없습니다."));

        userEntity.setUserNick(dto.getUserNick());
        if (dto.getUserPass() != null && !dto.getUserPass().isEmpty()) {
             userEntity.setUserPass(dto.getUserPass());
        }
        return userEntity;
    }

}
