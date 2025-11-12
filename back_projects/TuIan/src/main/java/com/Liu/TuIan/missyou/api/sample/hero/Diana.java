package com.Liu.TuIan.missyou.api.sample.hero;

import com.Liu.TuIan.missyou.api.sample.ISkill;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Component

public class  Diana implements ISkill {
    private String skillName = "Diana R";
    private String name;
    private Integer age;
    public Diana(String name, Integer age){
        this.name = name;
        this.age = age;
    }
    public Diana(){
        System.out.println("Hello Diana");
    }

        public void q(){
            System.out.println("Diana Q");
        }
        public void w(){
            System.out.println("Diana W");
        }
        public void e(){
            System.out.println("Diana E");
        }
        public void r(){
            System.out.println(this.skillName);
        }
    }
