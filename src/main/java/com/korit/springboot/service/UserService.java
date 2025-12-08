package com.korit.springboot.service;

import com.korit.springboot.dto.CreateUserReqDto;
import com.korit.springboot.entity.UserEntity;
import com.korit.springboot.exception.DuplicatedException;
import com.korit.springboot.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    //    @Autowired
    private final UserMapper userMapper;


    @Transactional(rollbackFor = Exception.class)
    public int createUser(CreateUserReqDto dto) {
        UserEntity userEntity = dto.toEntity();
        System.out.println(userEntity);
        userMapper.insert(userEntity);
        System.out.println(userEntity);
        return userEntity.getUserId();
    }

    public void duplicatedUsername(String username) {
        UserEntity foundUser = userMapper.findUserByUsername(username);
//        if (foundUser != null) {
//            MethodParameter methodParameter = new MethodParameter(this.getClass().getMethod("duplicatedUsername", String.class), );
//            BindingResult bindingResult = new BeanPropertyBindingResult(foundUser, "");
//            FieldError fieldError = new FieldError("username", "username", "이미 사용중인 사용자 이름입니다.");
//            bindingResult.addError(fieldError);
//            throw new MethodArgumentNotValidException(methodParameter, bindingResult);
//        }

        if (foundUser != null){
            throw new DuplicatedException("username", "이미 존재하는 사용자이름입니다.");
        }
    }
}