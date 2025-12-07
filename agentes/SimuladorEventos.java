package agentes;
import jade.core.Agent;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.FIPAAgentManagement.ServiceDescription;

public class SimuladorEventos extends Agent {
    @Override
    protected void setup() {
        System.out.println("Simulador Agent " + getLocalName() + " is ready.");

        // Registro en Páginas Amarillas
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(getAID());
        
        ServiceDescription sd = new ServiceDescription();
        sd.setType("simulacion-eventos");
        sd.setName("generador-eventos-parque");
        sd.addProperties(new jade.domain.FIPAAgentManagement.Property("tipo", "eventos-seguridad"));
        
        dfd.addServices(sd);
        
        try {
            DFService.register(this, dfd);
            System.out.println(getLocalName() + " registrado en Paginas Amarillas como proveedor de eventos.");
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }

        addBehaviour(new behaviours.SimuladorBehaviour(this, 5000));
    }
}