package caixa.hackathon.simulador.credsim.services;

import org.springframework.stereotype.Service;

import caixa.hackathon.simulador.credsim.models.requests.SimulationRequest;
import caixa.hackathon.simulador.credsim.models.responses.SimulationResponse;

@Service
public class SimulationService {

    public SimulationResponse simulateLoan(SimulationRequest simulationRequest) {
        return createSimulationResponse(simulationRequest.getValor(), simulationRequest.getPrazo());
    }

    private SimulationResponse createSimulationResponse(Long valor, Integer prazo) {
        
        return null;
    }
}
