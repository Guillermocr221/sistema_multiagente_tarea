package agentes;
import jade.core.Agent;
import jade.core.AID;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.FIPAAgentManagement.ServiceDescription;
import java.util.ArrayList;
import java.util.List;

// javac -cp .;jade.jar agentes/*.java behaviours/*.java
// java -cp .;jade.jar jade.Boot -gui -agents "SimuladorEventos:agentes.SimuladorEventos;Guardia1Activo:agentes.GuardiaAgent;OperadorCentral:agentes.OperadorCentral"

public class GuardiaAgent extends Agent {

    // Lista de operadores centrales encontrados
    private List<AID> operadoresCentrales = new ArrayList<>();

    @Override
    protected void setup() {
        System.out.println("Guardia Agent " + getLocalName() + " is ready.");
        
        // Registrar como servicio de seguridad
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(getAID());
        
        ServiceDescription sd = new ServiceDescription();
        sd.setType("servicio-seguridad");
        sd.setName("guardia-parque");
        sd.addProperties(new jade.domain.FIPAAgentManagement.Property("zona", "T-Rex"));
        
        dfd.addServices(sd);
        
        try {
            DFService.register(this, dfd);
            System.out.println(getLocalName() + " registrado como servicio de seguridad.");
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
        
        // Buscar servicios de operadores centrales
        buscarOperadoresCentrales();
        
        addBehaviour(new behaviours.GuardiaBehaviour(this, operadoresCentrales));
    }
    
    private void buscarOperadoresCentrales() {
        DFAgentDescription template = new DFAgentDescription();
        ServiceDescription sd = new ServiceDescription();
        sd.setType("operacion-central");
        template.addServices(sd);
        
        try {
            DFAgentDescription[] result = DFService.search(this, template);
            System.out.println(getLocalName() + " encontro " + result.length + " operadores centrales:");
            for (DFAgentDescription agente : result) {
                AID operador = agente.getName();
                operadoresCentrales.add(operador);
                System.out.println("- " + agente.getName().getLocalName());
            }
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }
}