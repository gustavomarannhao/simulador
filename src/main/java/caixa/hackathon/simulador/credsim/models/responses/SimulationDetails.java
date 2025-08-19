package caixa.hackathon.simulador.credsim.models.responses;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimulationDetails {

    private String tipo;
    private List<SimulationInstalmentsDetails> parcelas;
}
