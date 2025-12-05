package com.korit.springboot.controller;

import com.korit.springboot.dto.CreateUserReqDto;
import com.korit.springboot.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


// 1
@RestController
public class UserController {

  @Autowired
    private UserService userService;

    @PostMapping("/users")
    public ResponseEntity<?> create(@Valid @RequestBody CreateUserReqDto dto) {
        userService.createUser(dto);
        return ResponseEntity.ok().build();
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

