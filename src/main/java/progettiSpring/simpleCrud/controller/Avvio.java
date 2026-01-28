package progettiSpring.simpleCrud.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import progettiSpring.simpleCrud.model.Utente;
import progettiSpring.simpleCrud.repository.IRepoUtente;

@RestController // @RestController è per le architetture a n-livelli (microservizio), @Controller gestiamo richieste per le architetture a 3 lvl (monolite)
public class Avvio {
	@Autowired
	IRepoUtente iru; // DISACCOPPIAMENTO CIOE DEPENDECY INJECTION
	
	@GetMapping("/saluto") // end point del metodo cioè per mandare una richiesta al metodo saluto devo dire che la destinazione viene indicata come saluto
	public String saluto() { // lo slash viene messo come percorso
		return "ciao";
	}
	
	@GetMapping("/saluto2") 
	public String saluto(@RequestParam String parte1,String parte2) { 
		return parte1 + " " + parte2;
	}
	
	@GetMapping("/upsert")
	public String upsert(Utente utente) {
		iru.save(utente);
		return "Inserimento avvenuto con successo!";
	}
	
	@GetMapping("/readAll")
	public List<Utente> readAll() {
		return iru.findAll();
	}
	
	@GetMapping("/readOne")
	public Optional<Utente> readOne(@RequestParam int id) {
		return iru.findById(id);
	}
	
	@GetMapping("/remove")
	public String remove(@RequestParam int id) {
		iru.deleteById(id);
		return "Rimozione avvenuta con successo";
	}
}
