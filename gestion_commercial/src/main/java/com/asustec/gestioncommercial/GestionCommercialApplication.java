package com.asustec.gestioncommercial;

import com.asustec.gestioncommercial.entities.ProduitPrix;
import com.asustec.gestioncommercial.repositories.ProduitPrixRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionCommercialApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionCommercialApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(ProduitPrixRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.save(new ProduitPrix("P001", "PC Asus ROG", "Laptop Gamer haute performance", 15000));
				repository.save(new ProduitPrix("P002", "Souris Razer", "Souris gaming précision 20K DPI", 500));
				repository.save(new ProduitPrix("P003", "Clavier Corsair", "Clavier mécanique RGB", 1200));
				repository.save(new ProduitPrix("P004", "Écran Samsung Odyssey", "27 pouces QLED 240Hz", 4500));
				repository.save(new ProduitPrix("P005", "Casque HyperX Cloud II", "Son surround 7.1 confortable", 950));
				repository.save(new ProduitPrix("P006", "Tapis de souris XL", "Surface micro-texturée 900x400mm", 250));
				repository.save(new ProduitPrix("P007", "Chaise Gaming Noble", "Ergonomie premium cuir", 3800));
				repository.save(new ProduitPrix("P008", "Micro Blue Yeti", "Microphone USB pour streaming", 1350));
				repository.save(new ProduitPrix("P009", "Webcam Logitech C922", "Full HD 1080p avec trépied", 850));
				repository.save(new ProduitPrix("P010", "Enceintes Logitech Z623", "Système 2.1 certifié THX", 1600));
				System.out.println("10 produits initiaux créés dans le catalogue");
			}
		};
	}

}
