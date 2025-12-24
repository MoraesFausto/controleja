package com.moraesfausto.controleja;

import org.springframework.boot.SpringApplication;

public class TestControlejaApplication {

    public static void main(String[] args) {
        SpringApplication.from(ControlejaApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
