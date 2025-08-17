package org.talis.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.talis.pojo.Emp;
import org.talis.pojo.LoginInfo;
import org.talis.pojo.Result;
import org.talis.service.EmpService;

@Slf4j
@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private EmpService empService;
    @PostMapping
    public Result login(@RequestBody Emp emp)
    {

        log.info("login:{}",emp);
        LoginInfo info = empService.login(emp);
        if(info!=null)
            return Result.success(info);
        else
            return  Result.error("用户名或密码错误");
    }


}
