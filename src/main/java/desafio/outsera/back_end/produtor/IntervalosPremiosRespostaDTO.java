package desafio.outsera.back_end.produtor;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class IntervalosPremiosRespostaDTO {
    private final List<IntervaloPremioDTO> menores;
	private final List<IntervaloPremioDTO> maiores;

	public IntervalosPremiosRespostaDTO(List<IntervaloPremioDTO> menores, List<IntervaloPremioDTO> maiores) {
		this.menores = menores;
		this.maiores = maiores;
	}

	@JsonProperty("min")
	public List<IntervaloPremioDTO> getMenores() {
		return menores;
	}

	@JsonProperty("max")
	public List<IntervaloPremioDTO> getMaiores() {
		return maiores;
	}
}
