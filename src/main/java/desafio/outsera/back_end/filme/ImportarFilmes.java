package desafio.outsera.back_end.filme; 

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class ImportarFilmes implements ApplicationRunner {

	private final FilmeRepository filmeRepository;
	private final Resource arquivoCsv;

	public ImportarFilmes(FilmeRepository filmeRepository, @Value("${filmes.arquivo-csv}") Resource arquivoCsv) {
		this.filmeRepository = filmeRepository;
		this.arquivoCsv = arquivoCsv;
	}

	@Override
	public void run(ApplicationArguments argumentos) throws IOException {
		List<String> linhas = arquivoCsv.getContentAsString(StandardCharsets.UTF_8).lines().toList(); //le o arq e dividir em lista de linhas
		List<Filme> filmes = new ArrayList<>();

		for (int i = 1; i < linhas.size(); i++) {
			if (!linhas.get(i).isBlank()) {
				filmes.add(converterLinha(linhas.get(i), i + 1)); // converte a linha em filme
			}
		}

		//salva tud no H2
		filmeRepository.saveAll(filmes);
	}

	private Filme converterLinha(String linha, int numeroLinha) {
		String[] colunas = linha.split(";", -1);// -1 mantem a ultima coluna quando ela esta vazia (filme nao vencedor)

		if (colunas.length != 5 || !colunas[0].trim().matches("\\d{4}")) {
			throw new IllegalArgumentException("CSV invalido na linha " + numeroLinha
					+ ": esperado 5 colunas e ano com 4 numeros, mas a linha e \"" + linha + "\"");
		}

        //trim para retirar os espacos no final
		int ano = Integer.parseInt(colunas[0].trim());
		String titulo = colunas[1].trim();
		String estudios = colunas[2].trim();
		Set<String> produtores = separarProdutores(colunas[3]);
		boolean vencedor = colunas[4].trim().equalsIgnoreCase("yes");

		return new Filme(ano, titulo, estudios, produtores, vencedor);
	}

    //Transforma "A, B and C" em 3 nomes: A, B e C
	private Set<String> separarProdutores(String texto) {
		Set<String> produtores = new HashSet<>();

        //For para trocar "and" por virgula e depois separa os nomes por virgula
		for (String nome : texto.replace(" and ", ",").split(",")) {
			if (!nome.isBlank()) {
                //add o nome sem espacos no final 
				produtores.add(nome.trim());
			}
		}

		return produtores;
	}

}