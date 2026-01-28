package progettiSpring.simpleCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import progettiSpring.simpleCrud.model.Utente;



@Repository // segna il ruolo all'interfaccia e serve a dire che deve fare il crud
public interface IRepoUtente extends JpaRepository<Utente, Integer>{
	//save(T t) sia inserisci sia modifica
	
	//findAll ()
	
	//findById (int id) questa è con optional ed è la migliore perchè è la più generica
	// public Utente findById(int id); questa è senza optional 
	
	//deleteById(int id)
	
	//existById(int id)
}
