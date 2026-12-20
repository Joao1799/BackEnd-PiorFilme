package desafio.outsera.back_end.produtor;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IntervaloPremioDTO {
    private final String produtor;
    private final int intervalo;
    private final int vitoriaAnterior;
    private final int vitoriaSeguinte;

    public IntervaloPremioDTO(String produtor, int intervalo, int vitoriaAnterior, int vitoriaSeguinte) {
        this.produtor = produtor;
        this.intervalo = intervalo;
        this.vitoriaAnterior = vitoriaAnterior;
        this.vitoriaSeguinte = vitoriaSeguinte;
    }

    @JsonProperty("producer")
    public String getProdutor() {
        return produtor;
    }

    @JsonProperty("interval")
    public int getIntervalo() {
        return intervalo;
    }

    @JsonProperty("previousWin")
    public int getVitoriaAnterior() {
        return vitoriaAnterior;
    }

    @JsonProperty("followingWin")
    public int getVitoriaSeguinte() {
        return vitoriaSeguinte;
    }
}