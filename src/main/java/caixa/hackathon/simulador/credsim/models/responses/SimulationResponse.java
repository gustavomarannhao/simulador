package caixa.hackathon.simulador.credsim.models.responses;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimulationResponse {

    private Long idSimulacao;
    private Long codigoProduto;
    private String descricaoProduto;
    private Double taxaJuros;
    private List<SimulationDetails> resuladosSimulacao;
}
