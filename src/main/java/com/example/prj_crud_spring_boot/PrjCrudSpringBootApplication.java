package com.example.prj_crud_spring_boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan({"com.tecsup.demo", "com.example.prj_crud_spring_boot"})
@EnableJpaRepositories("com.tecsup.demo.domain.persistence")
@EntityScan("com.tecsup.demo.domain.entities")
public class PrjCrudSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrjCrudSpringBootApplication.class, args);
    }

}
