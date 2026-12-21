package desafio.outsera.back_end;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.DisplayName;
import desafio.outsera.back_end.filme.FilmeRepository;

@SpringBootTest
class ImportarFilmesIntegracaoTest {

	@Autowired
	private FilmeRepository filmeRepository;

	@Test
	@DisplayName("Importa todos os filmes da proposta")
	void importaTodosOsFilmesDaProposta() {
		assertThat(filmeRepository.count()).isEqualTo(206);
	}

	@Test
	@DisplayName("Não inicia com ano inválido")
	void naoIniciaComAnoInvalido() {
		assertThatThrownBy(() -> iniciarComArquivo("ano-invalido.csv"))
				.hasMessageContaining("linha 3");
	}

	@Test
	@DisplayName("Não inicia com coluna faltando")
	void naoIniciaComColunaFaltando() {
		assertThatThrownBy(() -> iniciarComArquivo("coluna-faltando.csv"))
				.hasMessageContaining("linha 2");
	}

	@Test
	@DisplayName("Não inicia com arquivo inexistente")
	void naoIniciaComArquivoInexistente() {
		assertThatThrownBy(() -> iniciarComArquivo("inexistente.csv"))
				.hasRootCauseInstanceOf(FileNotFoundException.class);
	}

	private void iniciarComArquivo(String arquivo) {
		SpringApplication.run(BackEndApplication.class,
				"--server.port=0", "--filmes.arquivo-csv=classpath:csv/" + arquivo).close();
	}
}