
package behaviours;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;
import jade.core.AID;

import java.util.List;


public class GuardiaBehaviour extends CyclicBehaviour {
     private List<AID> operadoresCentrales;

    public GuardiaBehaviour(Agent a,  List<AID> operadores) {
        super(a);
        this.operadoresCentrales = operadores;
    }

    @Override
    public void action() {
        ACLMessage msg = myAgent.receive();
        
        if (msg != null) {
            String mensajeRecibido = msg.getContent();
            System.out.println(myAgent.getLocalName() + 
                " recibio (" + ACLMessage.getPerformative(msg.getPerformative()) + 
                ") de " + msg.getSender().getLocalName() + 
                ": " + mensajeRecibido);

            // Mensaje para reenviar a operadores centrales
            ACLMessage alert = new ACLMessage(msg.getPerformative());
            alert.setContent("Guardia → " + mensajeRecibido);

            for (AID operador : operadoresCentrales) {
                alert.addReceiver(operador);
            }
            
            myAgent.send(alert);
            System.out.println(myAgent.getLocalName() + " envio reporte a operadores centrales.");
            
        } else {
            block(); 
        }
    }

}

