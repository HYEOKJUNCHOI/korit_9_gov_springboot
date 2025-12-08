package com.korit.springboot.controller;

import com.korit.springboot.dto.CreateUserReqDto;
import com.korit.springboot.entity.UserEntity;
import com.korit.springboot.mapper.UserMapper;
import com.korit.springboot.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


// 1
@RestController
@RequiredArgsConstructor // <-- final 붙은 애들만 생성자 생성해줌
public class UserController {

//  @Autowired
    private final UserService userService;

    @PostMapping("/api/users")
    // post/Json이면 @ReqBody get은 @ReqParam
    public ResponseEntity<Map<String, Integer>> create(@Valid @RequestBody CreateUserReqDto dto) {
        userService.duplicatedUsername(dto.getUsername());
        int createdUserId = userService.createUser(dto);
        return ResponseEntity.ok(Map.of("createdUsrId", createdUserId));
    }


}

//
//    @GetMapping("/users")
//    public Map<String, String> getUsers(HttpServletResponse response) {
//        response.setStatus(400);
//        response.setContentType("application/json");
//        return Map.of("username", username, "password", password);
//    }
//


    /// /////////////////////////////////


//    @GetMapping("/users")
//    public ResponseEntity<Map<String, String>> getUsers() {
//        return  ResponseEntity.ok(Map.of("username", username , "password", password));
//    }


    // mvc  = ssr
    // 요청 , 응답 데이터 = DTO

    // 컨트롤러인데 @ResponseBody가 붙은 상태면 , 데이터인 문자열 응답
    //  or ResponseBody제거 , RestController

