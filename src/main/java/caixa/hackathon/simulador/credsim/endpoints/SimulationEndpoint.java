package caixa.hackathon.simulador.credsim.endpoints;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import caixa.hackathon.simulador.credsim.models.requests.SimulationRequest;
import caixa.hackathon.simulador.credsim.models.responses.SimulationResponse;
import caixa.hackathon.simulador.credsim.services.SimulationService;

@RestController
public class SimulationEndpoint {

    private final SimulationService simulationService;

    public SimulationEndpoint(SimulationService simulationService) {
        this.simulationService = simulationService;
    }
    
    @PostMapping("/simulacao-emprestimo")
    public ResponseEntity<SimulationResponse> simulateLoan(@Validated SimulationRequest request) {
        SimulationResponse result = simulationService.simulateLoan(request);
        return ResponseEntity.accepted().body(result);
    }
}
