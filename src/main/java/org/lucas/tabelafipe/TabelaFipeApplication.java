package org.lucas.tabelafipe;

import org.lucas.tabelafipe.main.Main;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TabelaFipeApplication implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        Main main = new Main();
        main.menu();
    }

    public static void main(String[] args) {
        SpringApplication.run(TabelaFipeApplication.class, args);
    }

}
