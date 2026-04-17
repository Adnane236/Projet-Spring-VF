package com.asustec.gestionstock;

import com.asustec.gestionstock.entities.ProduitStock;
import com.asustec.gestionstock.repositories.ProduitStockRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionStockApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionStockApplication.class, args);
	}

	@Bean
	CommandLineRunner initStock(ProduitStockRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.save(new ProduitStock("P001", 5));
				repository.save(new ProduitStock("P002", 45));
				repository.save(new ProduitStock("P003", 20));
				repository.save(new ProduitStock("P004", 12));
				repository.save(new ProduitStock("P005", 30));
				repository.save(new ProduitStock("P006", 50));
				repository.save(new ProduitStock("P007", 8));
				repository.save(new ProduitStock("P008", 15));
				repository.save(new ProduitStock("P009", 25));
				repository.save(new ProduitStock("P010", 18));
				System.out.println("Stocks pour 10 produits initialisés");
			}
		};
	}

}
