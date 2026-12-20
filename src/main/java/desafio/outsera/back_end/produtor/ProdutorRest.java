package desafio.outsera.back_end.produtor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtores")
public class ProdutorRest {

    private final IntervaloPremioService intervaloPremiosService;

	public ProdutorRest(IntervaloPremioService intervaloPremiosService) {
		this.intervaloPremiosService = intervaloPremiosService;
	}

	@GetMapping("/intervalos-premios")
	public IntervalosPremiosRespostaDTO buscarIntervalosPremios() {
		return intervaloPremiosService.buscarMenoresEMaioresIntervalos();
	}

    
}
