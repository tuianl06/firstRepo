package com.Liu.TuIan.missyou.api.sample;

import com.Liu.TuIan.missyou.api.sample.hero.Diana;
import com.Liu.TuIan.missyou.api.sample.hero.Irelia;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HeroConfiguration {
    //@Bean

    public ISkill diana(){
        return new Diana("Diana", 18);
    }

    @Bean

    public ISkill irelia(){
        return new Irelia();
    }
}



