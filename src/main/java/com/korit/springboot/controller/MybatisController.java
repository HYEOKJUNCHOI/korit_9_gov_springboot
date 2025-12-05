package com.korit.springboot.controller;

import com.korit.springboot.dto.InsertProductReqDto;
import com.korit.springboot.dto.InsertStudyReqDto;
import com.korit.springboot.mapper.ProductMapper;
import com.korit.springboot.mapper.StudyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
public class MybatisController {

    @Autowired
    private StudyMapper studyMapper;
    @Autowired
    private ProductMapper productMapper;

    @PostMapping("/mybatis/study")
    public ResponseEntity<?> insert(@RequestBody InsertStudyReqDto dto) {
        studyMapper.insert(dto.getName(), dto.getAge());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/mybatis/study")
    public ResponseEntity<List<Map<String, Object>>> getAll() {
        return ResponseEntity.ok(studyMapper.findALl());
    }

    @GetMapping("/mybatis/study/names")
    public ResponseEntity<List<String>> getNames()  {
        return ResponseEntity.ok(studyMapper.findAllName());
    }

    @PostMapping("/mybatis/product")
    public ResponseEntity<?> insertProduct(@RequestBody InsertProductReqDto dto) {
        productMapper.insertProduct(dto.getSize(), dto.getProductName(), dto.getPrice());
        return ResponseEntity.ok().build();
    }

}