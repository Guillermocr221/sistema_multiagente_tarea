package behaviours;

import jade.core.behaviours.TickerBehaviour;
import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.core.AID;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.FIPAAgentManagement.ServiceDescription;

import java.util.Random;

public class SimuladorBehaviour extends TickerBehaviour {

    public SimuladorBehaviour(Agent a, long period) {
        super(a, period);
    }

    @Override
    public void onTick() {
        System.out.println("----------------------------------------------------------------");
        System.out.println(getAgent().getLocalName() + " esta simulando evento");
        Random rand = new Random();
        int evento = rand.nextInt(4);

        ACLMessage msg = new ACLMessage(evento == 0 ? ACLMessage.REQUEST : ACLMessage.INFORM);
        switch(evento) {
            case 0: msg.setContent("Cerca afectada en recinto T-Rex"); break;
            case 1: msg.setContent("Robo en tienda de souvenirs"); break;
            case 2: msg.setContent("Persona sospechosa cerca de zona infantil"); break;
            default: msg.setContent("Todo normal en el parque."); break;
        }

        // Buscar todos los guardias en DF (servicio "servicio-seguridad")
        DFAgentDescription template = new DFAgentDescription();
        ServiceDescription sd = new ServiceDescription();
        sd.setType("servicio-seguridad");
        template.addServices(sd);

        try {
            DFAgentDescription[] result = DFService.search(myAgent, template);

            if (result.length > 0) {
                for (DFAgentDescription agente : result) {
                    AID guardia = agente.getName();
                    msg.addReceiver(guardia);
                    System.out.println(" * Evento enviado a " + guardia.getLocalName());
                }
                getAgent().send(msg);
            } else {
                System.out.println("⚠ No se encontraron guardias en DF para enviar el evento.");
            }

        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }
}