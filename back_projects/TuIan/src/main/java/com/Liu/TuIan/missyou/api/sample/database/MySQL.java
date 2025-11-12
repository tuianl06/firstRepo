package com.Liu.TuIan.missyou.api.sample.database;

import com.Liu.TuIan.missyou.api.sample.IConnect;


public class MySQL implements IConnect {

    private String ip = "localhost";

    private int port = 3306;

    public MySQL(int port, String ip) {
        this.port = port;
        this.ip = ip;
    }

    public MySQL() {
    }


    @Override
    public void connect() {
        System.out.println(this.ip + ":" + this.port);

    }


    public void setIp(String ip) {
        this.ip = ip;
    }

    public void setPort(int port) {
        this.port = port;
    }
}