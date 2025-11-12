package com.Liu.TuIan.missyou.api.sample.condition;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

import static org.springframework.context.annotation.ConditionContext.*;

//条件类
public class DianaCondition implements Condition {

    @Override
    public boolean matches(ConditionContext Context, AnnotatedTypeMetadata metadata) {
        String name = Context.getEnvironment().getProperty("hero.condition");
        return "diana".equalsIgnoreCase(name);
        //return name.equalsIgnoreCase("Diana");
    }
}
