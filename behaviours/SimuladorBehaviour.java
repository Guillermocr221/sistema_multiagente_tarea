package behaviours;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.TickerBehaviour;
import jade.lang.acl.ACLMessage;
import utilidades.PaginasAmarillas;

import java.util.List;
import java.util.Random;

/** Genera eventos periódicos y los envía al guardia de la zona afectada. */
public class SimuladorBehaviour extends TickerBehaviour {

    private final Random random = new Random();

    public SimuladorBehaviour(Agent a, long period) {
        super(a, period);
    }

    @Override
    public void onTick() {
        // REQUEST = emergencia que exige respuesta, INFORM = aviso
        switch (random.nextInt(4)) {
            case 0:
                enviarEvento(ACLMessage.REQUEST, "Cerca afectada en recinto T-Rex", "T-Rex");
                break;
            case 1:
                enviarEvento(ACLMessage.INFORM, "Robo en tienda de souvenirs", "Tienda");
                break;
            case 2:
                enviarEvento(ACLMessage.INFORM, "Persona sospechosa en zona infantil", "Infantil");
                break;
            default:
                enviarEvento(ACLMessage.INFORM, "Todo normal en el parque.", null);
                break;
        }
    }

    private void enviarEvento(int performativa, String descripcion, String zona) {
        System.out.println("----------------------------------------------------------------");
        System.out.println("Evento: " + descripcion);

        List<AID> guardias = PaginasAmarillas.buscar(myAgent, PaginasAmarillas.SEGURIDAD, zona);
        if (guardias.isEmpty() && zona != null) {
            // Nadie cubre esa zona: lo atiende cualquier otro guardia
            guardias = PaginasAmarillas.buscar(myAgent, PaginasAmarillas.SEGURIDAD);
        }
        if (guardias.isEmpty()) {
            System.out.println("! No hay guardias disponibles para atender el evento.");
            return;
        }

        // Un solo guardia por evento, para no duplicar reportes
        AID guardia = guardias.get(random.nextInt(guardias.size()));
        ACLMessage msg = new ACLMessage(performativa);
        msg.setContent(descripcion);
        msg.addReceiver(guardia);
        myAgent.send(msg);
    }
}
