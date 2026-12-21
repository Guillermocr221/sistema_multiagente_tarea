package behaviours;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;
import utilidades.PaginasAmarillas;

import java.util.List;

/** Recibe eventos y los reporta a los operadores centrales disponibles. */
public class GuardiaBehaviour extends CyclicBehaviour {

    // Solo eventos: así no se reenvían los avisos de error de la plataforma
    private static final MessageTemplate EVENTOS = MessageTemplate.or(
            MessageTemplate.MatchPerformative(ACLMessage.REQUEST),
            MessageTemplate.MatchPerformative(ACLMessage.INFORM));

    public GuardiaBehaviour(Agent a) {
        super(a);
    }

    @Override
    public void action() {
        ACLMessage msg = myAgent.receive(EVENTOS);
        if (msg == null) {
            block();
            return;
        }

        String nombre = myAgent.getLocalName();
        System.out.println(nombre + " recibio (" + ACLMessage.getPerformative(msg.getPerformative())
                + ") de " + msg.getSender().getLocalName() + ": " + msg.getContent());

        // Se busca en cada reporte para detectar operadores que entren o salgan del sistema
        List<AID> operadores = PaginasAmarillas.buscar(myAgent, PaginasAmarillas.OPERACION_CENTRAL);
        if (operadores.isEmpty()) {
            System.out.println("! " + nombre + " no encontro operadores centrales para reportar.");
            return;
        }

        ACLMessage reporte = new ACLMessage(msg.getPerformative());
        reporte.setContent(msg.getContent());
        for (AID operador : operadores) {
            reporte.addReceiver(operador);
        }
        System.out.println(nombre + " envia reporte al operador central.");
        myAgent.send(reporte);
    }
}
