package behaviours;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;

/** Decide la acción a tomar, la confirma al guardia y lleva la cuenta de incidentes. */
public class OperadorCentralBehaviour extends CyclicBehaviour {

    private static final MessageTemplate REPORTES = MessageTemplate.or(
            MessageTemplate.MatchPerformative(ACLMessage.REQUEST),
            MessageTemplate.MatchPerformative(ACLMessage.INFORM));

    private int incidentes = 0;

    public OperadorCentralBehaviour(Agent a) {
        super(a);
    }

    @Override
    public void action() {
        ACLMessage msg = myAgent.receive(REPORTES);
        if (msg == null) {
            block();
            return;
        }

        String accion = decidirAccion(msg);
        System.out.println(myAgent.getLocalName() + " recibio reporte de " + msg.getSender().getLocalName());

        if (accion == null) {
            System.out.println("* Sin novedades, no se requiere accion.");
        } else {
            incidentes++;
            System.out.println("* Accion: " + accion);
            System.out.println("* Incidentes atendidos: " + incidentes);
        }

        ACLMessage confirmacion = msg.createReply();
        confirmacion.setPerformative(ACLMessage.CONFIRM);
        confirmacion.setContent(accion == null ? "Sin novedades." : accion);
        myAgent.send(confirmacion);
    }

    /** Devuelve la acción a tomar, o null si no hace falta ninguna. */
    private String decidirAccion(ACLMessage msg) {
        String reporte = msg.getContent() == null ? "" : msg.getContent();

        if (reporte.contains("Cerca")) {
            return "Enviar equipo de seguridad y mantenimiento.";
        } else if (reporte.contains("Robo")) {
            return "Avisar a la policia.";
        } else if (reporte.contains("sospechosa")) {
            return "Revisar camaras y verificar identidad.";
        } else if (msg.getPerformative() == ACLMessage.REQUEST) {
            return "Enviar equipo de seguridad."; // Emergencia no reconocida
        }
        return null;
    }
}
