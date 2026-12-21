package desafio.outsera.back_end;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.DisplayName;

@SpringBootTest
@AutoConfigureMockMvc
class IntervaloPremiosIntegracaoTest {


	@Autowired
	private MockMvc mockMvc;


	@Test
	@DisplayName("Retorna intervalos do arquivo da proposta")
	void retornaIntervalosDoArquivoDaProposta() throws Exception {
		verificarResposta("""
				{
				  "min": [
                  {"producer": "Joel Silver", "interval": 1, "previousWin": 1990, "followingWin": 1991}
                  ],
				  "max": [
                  {"producer": "Matthew Vaughn", "interval": 13, "previousWin": 2002, "followingWin": 2015}
                  ]
				}
				""");
	}

	@Nested
	@DisplayName("Com empates")
	@TestPropertySource(properties = "filmes.arquivo-csv=classpath:csv/empates.csv")
	class ComEmpates {

		@Test
		void retornaTodosOsEmpatados() throws Exception {
			verificarResposta("""
					{
					  "min": [
					    {"producer": "Ana Souza", "interval": 1, "previousWin": 2000, "followingWin": 2001},
					    {"producer": "Ana Souza", "interval": 1, "previousWin": 2001, "followingWin": 2002},
					    {"producer": "Davi Reis", "interval": 1, "previousWin": 2001, "followingWin": 2002}
					  ],
					  "max": [
					    {"producer": "Bruno Lima", "interval": 10, "previousWin": 2000, "followingWin": 2010},
					    {"producer": "Carla Dias", "interval": 10, "previousWin": 2001, "followingWin": 2011}
					  ]
					}
					""");
		}
	}

	
	@Nested
	@DisplayName("Com prêmios no mesmo ano")
	@TestPropertySource(properties = "filmes.arquivo-csv=classpath:csv/mesmo-ano.csv")
	class ComPremiosNoMesmoAno {

		@Test
		void retornaIntervaloZero() throws Exception {
			verificarResposta("""
					{
					  "min": [{"producer": "Ana Souza", "interval": 0, "previousWin": 1990, "followingWin": 1990}],
					  "max": [{"producer": "Ana Souza", "interval": 5, "previousWin": 1990, "followingWin": 1995}]
					}
					""");
		}
	}

	@Nested
	@DisplayName("Sem intervalos")
	@TestPropertySource(properties = "filmes.arquivo-csv=classpath:csv/sem-intervalos.csv")
	class SemIntervalos {

		@Test
		void retornaListasVazias() throws Exception {
			verificarResposta("""
					{"min": [], "max": []}
					""");
		}
	}

	private void verificarResposta(String jsonEsperado) throws Exception {
		mockMvc.perform(get("/produtores/intervalos-premios"))
				.andExpect(status().isOk())
				.andExpect(content().json(jsonEsperado, JsonCompareMode.STRICT));
	}
}