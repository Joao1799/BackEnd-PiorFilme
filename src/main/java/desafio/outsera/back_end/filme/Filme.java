package desafio.outsera.back_end.filme; 

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Filme {

	@Id
	@GeneratedValue
	private Long id;
	private int ano;
	private String titulo;
	private String estudios;
	private boolean vencedor;

	@ElementCollection
	@Column(name = "nome")
	private Set<String> produtores;

	protected Filme() {
	}

	public Filme(int ano, String titulo, String estudios, Set<String> produtores, boolean vencedor) {
		this.ano = ano;
		this.titulo = titulo;
		this.estudios = estudios;
		this.produtores = produtores;
		this.vencedor = vencedor;
	}

	public int getAno() {
		return ano;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getEstudios() {
		return estudios;
	}

	public Set<String> getProdutores() {
		return produtores;
	}

	public boolean isVencedor() {
		return vencedor;
	}

}

