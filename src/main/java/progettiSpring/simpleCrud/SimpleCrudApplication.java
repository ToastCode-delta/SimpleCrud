package progettiSpring.simpleCrud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import progettiSpring.simpleCrud.controller.Avvio;
import progettiSpring.simpleCrud.repository.IRepoUtente;

@SpringBootApplication
public class SimpleCrudApplication {

    private final IRepoUtente IRepoUtente;

    private final Avvio avvio;

    SimpleCrudApplication(Avvio avvio, IRepoUtente IRepoUtente) {
        this.avvio = avvio;
        this.IRepoUtente = IRepoUtente;
    }

	public static void main(String[] args) {
		SpringApplication.run(SimpleCrudApplication.class, args);
		System.out.println("Versione 1");
		System.out.println("App in ascolto sulla porta 8095");
	}

}
