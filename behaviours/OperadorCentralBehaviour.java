package behaviours;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.Agent;
import jade.lang.acl.ACLMessage;

public class OperadorCentralBehaviour extends CyclicBehaviour {
    private String mensajeRecibido;

    public OperadorCentralBehaviour(Agent a) {
        super(a);
        this.mensajeRecibido = "";
    }

    @Override
    public void action() {
        
        ACLMessage msg = myAgent.blockingReceive();
        if (msg != null) {
            mensajeRecibido = msg.getContent();
                     
            if (msg.getPerformative() == ACLMessage.REQUEST) {
                System.out.println("* Accion: Enviar equipo de seguridad.");
            } else if (msg.getPerformative() == ACLMessage.INFORM) {
                if (mensajeRecibido.contains("Robo")) {
                    System.out.println("* Accion: Avisar a la policia.");
                } else if (mensajeRecibido.contains("Cerca")) {
                    System.out.println("* Accion: Desplegar mantenimiento.");
                }
            }          
            
        }   
        
    }

}