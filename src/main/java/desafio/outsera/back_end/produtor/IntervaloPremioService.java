package desafio.outsera.back_end.produtor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import desafio.outsera.back_end.filme.FilmeRepository;

@Service
public class IntervaloPremioService {

	private final FilmeRepository filmeRepositorio;

	public IntervaloPremioService(FilmeRepository filmeRepositorio) {
		this.filmeRepositorio = filmeRepositorio;
	}

	public IntervalosPremiosRespostaDTO buscarMenoresEMaioresIntervalos() {
		List<IntervaloPremioDTO> intervalos = calcularIntervalos(filmeRepositorio.buscarVitoriasOrdenadasPorProdutorEAno());

		if (intervalos.isEmpty()) {
			return new IntervalosPremiosRespostaDTO(List.of(), List.of());
		}

		//lambda pra calcular menor e maior intervalo entre os produtores
		int menorIntervalo = intervalos.stream().mapToInt(IntervaloPremioDTO::getIntervalo).min().getAsInt();
		int maiorIntervalo = intervalos.stream().mapToInt(IntervaloPremioDTO::getIntervalo).max().getAsInt();


		return new IntervalosPremiosRespostaDTO(
				filtrarPorIntervalo(intervalos, menorIntervalo),
				filtrarPorIntervalo(intervalos, maiorIntervalo));
	}

	private List<IntervaloPremioDTO> calcularIntervalos(List<VitoriaProdutor> vitorias) {
		List<IntervaloPremioDTO> intervalos = new ArrayList<>();

		//comeca com 1 pq cada vitoria e comparada com que vem antes dela 
		for (int i = 1; i < vitorias.size(); i++) {
			VitoriaProdutor anterior = vitorias.get(i - 1);
			VitoriaProdutor seguinte = vitorias.get(i);

			// Se o produtor mudou, as duas vitórias não formam um intervalo.
			if (anterior.produtor().equals(seguinte.produtor())) {

				intervalos.add(new IntervaloPremioDTO(
						seguinte.produtor(),
						seguinte.ano() - anterior.ano(),
						anterior.ano(),
						seguinte.ano()));

			}
		}
		return intervalos;
	}

	private List<IntervaloPremioDTO> filtrarPorIntervalo(List<IntervaloPremioDTO> intervalos, int intervalo) {
		return intervalos.stream()
				.filter(intervaloPremio -> intervaloPremio.getIntervalo() == intervalo)
				.toList();
	}
}