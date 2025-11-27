package org.example.current_project;

import org.springframework.boot.SpringApplication;

public class TestCurrentProjectApplication {

    public static void main(String[] args) {
        SpringApplication.from(CurrentProjectApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
