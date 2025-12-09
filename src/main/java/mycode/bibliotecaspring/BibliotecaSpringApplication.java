package mycode.bibliotecaspring;

import mycode.bibliotecaspring.view.View;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BibliotecaSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaSpringApplication.class, args);
    }

    @Bean
    CommandLineRunner show(View view) {
        return args -> {
            view.play();


        };

    }
}
