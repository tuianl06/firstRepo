package com.Liu.TuIan.missyou.api.sample.hero;

import com.Liu.TuIan.missyou.api.sample.ISkill;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary//使得在camille diana irelia中选择该primary类
//@Component
public class Irelia implements ISkill {
    public Irelia(){
        System.out.println("Hello Irelia");
    }

    public void q(){
        System.out.println("Irelia Q");
    }
    public void w(){
        System.out.println("Irelia W");
    }
    public void e(){
        System.out.println("Irelia E");
    }
    public void r(){
        System.out.println("Irelia R");
    }
}

//@Conditional 条件注解
//编写自定义条件注解
//@conditional+condition接口