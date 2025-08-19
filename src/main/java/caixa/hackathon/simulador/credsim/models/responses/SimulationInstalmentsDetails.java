package caixa.hackathon.simulador.credsim.models.responses;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimulationInstalmentsDetails {

    private Integer numero;
    private Double valorAmortizacao;
    private Double valorJuros;
    private Double valorPrestacao;
}
