package desafio.outsera.back_end.produtor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtores")
public class ProdutorRest {

    private final IntervaloPremioService intervaloPremioService;

	public ProdutorRest(IntervaloPremioService intervaloPremioService) {
		this.intervaloPremioService = intervaloPremioService;
	}

	@GetMapping("/intervalos-premios")
	public IntervalosPremiosRespostaDTO buscarIntervalosPremios() {
		return intervaloPremioService.buscarMenoresEMaioresIntervalos();
	}

}
