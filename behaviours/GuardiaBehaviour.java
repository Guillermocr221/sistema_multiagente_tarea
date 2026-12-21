package behaviours;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.domain.AMSService;
import jade.domain.FIPAException;
import jade.lang.acl.ACLMessage;
import utilidades.PaginasAmarillas;

import java.util.List;

/** Reporta los eventos a los operadores centrales y recibe la confirmación de la acción tomada. */
public class GuardiaBehaviour extends CyclicBehaviour {

    public GuardiaBehaviour(Agent a) {
        super(a);
    }

    @Override
    public void action() {
        ACLMessage msg = myAgent.receive();
        if (msg == null) {
            block();
            return;
        }

        switch (msg.getPerformative()) {
            case ACLMessage.REQUEST:
            case ACLMessage.INFORM:
                reportarEvento(msg);
                break;
            case ACLMessage.CONFIRM:
                System.out.println(myAgent.getLocalName() + " recibio confirmacion de "
                        + msg.getSender().getLocalName() + ": " + msg.getContent());
                break;
            case ACLMessage.FAILURE:
                descartarOperador(msg);
                break;
            default:
                break;
        }
    }

    private void reportarEvento(ACLMessage evento) {
        String nombre = myAgent.getLocalName();
        System.out.println(nombre + " recibio (" + ACLMessage.getPerformative(evento.getPerformative())
                + ") de " + evento.getSender().getLocalName() + ": " + evento.getContent());

        // Se busca en cada reporte para detectar operadores que entren o salgan del sistema
        List<AID> operadores = PaginasAmarillas.buscar(myAgent, PaginasAmarillas.OPERACION_CENTRAL);
        if (operadores.isEmpty()) {
            System.out.println("! " + nombre + " no encontro operadores centrales para reportar.");
            return;
        }

        ACLMessage reporte = new ACLMessage(evento.getPerformative());
        reporte.setContent(evento.getContent());
        for (AID operador : operadores) {
            reporte.addReceiver(operador);
        }
        System.out.println(nombre + " envia reporte al operador central.");
        myAgent.send(reporte);
    }

    /** La plataforma (AMS) avisa que un reporte no pudo entregarse: se descarta a ese operador. */
    private void descartarOperador(ACLMessage fallo) {
        if (!myAgent.getAMS().equals(fallo.getSender())) {
            return;
        }
        try {
            AID caido = AMSService.getFailedReceiver(myAgent, fallo);
            if (!myAgent.getDefaultDF().equals(caido)) {
                PaginasAmarillas.retirar(myAgent, caido);
                System.out.println("! " + caido.getLocalName() + " no responde. "
                        + myAgent.getLocalName() + " lo retira del directorio.");
            }
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }
}
