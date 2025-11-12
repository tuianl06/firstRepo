package com.Liu.TuIan.missyou.api.v1;

import com.Liu.TuIan.missyou.api.sample.IConnect;
import com.Liu.TuIan.missyou.api.sample.ISkill;
import com.Liu.TuIan.missyou.exception.http.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/banner")
public class BannerController {

 //   @Qualifier("irelia")
    @Autowired

    private ISkill iSkill;

    @GetMapping("/test")
    public String test() {
        ISkill.r();
        throw new RuntimeException("10001");
        //throw new RuntimeException("这里错了");
        //return "Hello world";

    }

    }

