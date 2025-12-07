package agentes;
import jade.core.Agent;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.FIPAAgentManagement.ServiceDescription;

public class OperadorCentral extends Agent {
    @Override
    protected void setup() {
        System.out.println("Operador Central Agent " + getLocalName() + " is ready.");
        
        // Registrar en Páginas Amarillas
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(getAID());
        
        ServiceDescription sd = new ServiceDescription();
        sd.setType("operacion-central");
        sd.setName("control-central-parque");
        sd.addProperties(new jade.domain.FIPAAgentManagement.Property("capacidad", "coordinacion-emergencias"));
        
        dfd.addServices(sd);
        
        try {
            DFService.register(this, dfd);
            System.out.println(getLocalName() + " registrado como servicio de operacion central.");
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
        
        addBehaviour(new behaviours.OperadorCentralBehaviour(this));
    }

}