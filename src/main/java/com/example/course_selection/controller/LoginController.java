package com.example.course_selection.controller;

import com.example.course_selection.common.Result;
import com.example.course_selection.dto.LoginDTO;
import com.example.course_selection.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping
    public Result login(@Valid @RequestBody LoginDTO dto) {
        return Result.success(loginService.login(dto));
    }
}

