package com.example.demo.students;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig {

    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository) {
        return args -> {
          Student mariam = new Student("Mariam", LocalDate.of(2000, Month.JANUARY, 5), 34);
          Student alex = new Student("Alex", LocalDate.of(2000, Month.JANUARY, 5), 34);

          studentRepository.saveAll(List.of(mariam, alex));
        };
    }
}
