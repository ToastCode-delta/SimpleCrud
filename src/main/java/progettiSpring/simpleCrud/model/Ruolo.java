package progettiSpring.simpleCrud.model;

import java.util.List;


import jakarta.persistence.*;


@Entity
@Table(name = "ruoli")
public class Ruolo {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(length = 30,nullable = false, unique = true)
	private String nomeRuolo;
	
	@OneToMany(mappedBy = "ruolo",fetch=FetchType.LAZY) // se da una parte c'è un join column, dall'altra parte ci deve stare un mappedby con il
	private List<Account> accounts; // nome della variabile mappata
	
	public List<Account> getAccounts() {
		return accounts;
	}
	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNomeRuolo() {
		return nomeRuolo;
	}
	public void setNomeRuolo(String nomeRuolo) {
		this.nomeRuolo = nomeRuolo;
	}
}
