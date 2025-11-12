package com.Liu.TuIan.missyou.api.sample;

import com.Liu.TuIan.missyou.api.sample.database.MySQL;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseConfiguration {
    @Value("${mysql.ip}")
    private String ip;

    @Value("${mysql.port}")
    private Integer port;
    //@Bean
    public IConnect mysql(){
        return new MySQL(this.port, this.ip);
    }
}
