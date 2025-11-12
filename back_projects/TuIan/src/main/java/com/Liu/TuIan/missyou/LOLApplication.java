package com.Liu.TuIan.missyou;

import com.Liu.TuIan.missyou.api.sample.EnableLOLConfiguration;
import com.Liu.TuIan.missyou.api.sample.HeroConfiguration;
import com.Liu.TuIan.missyou.api.sample.ISkill;
import com.Liu.TuIan.missyou.api.sample.LOLConfigurationSelector;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

@EnableLOLConfiguration
public class LOLApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext context =
                new SpringApplicationBuilder(LOLApplication.class)
                        .web(WebApplicationType.NONE)
                        .run(args);
        ISkill iSkill = (ISkill) context.getBean("irelia");
        ISkill.r();
    }
}
