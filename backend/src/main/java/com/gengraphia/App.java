package com.gengraphia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.gengraphia.generator.GraphGenerator;
import com.gengraphia.config.ConfigLoader;

@SpringBootApplication
public class App {
    public static void main(String[] args) throws Exception {
        // If run with Spring profile 'local', start HTTP API + CLI
        SpringApplication.run(App.class, args);
    }
}
