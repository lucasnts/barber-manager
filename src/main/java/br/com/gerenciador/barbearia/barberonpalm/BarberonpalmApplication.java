package br.com.gerenciador.barbearia.barberonpalm;

import br.com.gerenciador.barbearia.barberonpalm.model.Barbeiro;
import br.com.gerenciador.barbearia.barberonpalm.repository.BarbeiroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BarberonpalmApplication {

	public static void main(String[] args) {
		SpringApplication.run(BarberonpalmApplication.class, args);
	}

}
