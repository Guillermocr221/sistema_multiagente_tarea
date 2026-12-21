package utilidades;

import jade.core.AID;
import jade.core.Agent;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.FIPAAgentManagement.Property;
import jade.domain.FIPAAgentManagement.ServiceDescription;

import java.util.ArrayList;
import java.util.List;

/** Registro y búsqueda de servicios en las páginas amarillas (DF) de JADE. */
public class PaginasAmarillas {

    public static final String SEGURIDAD = "servicio-seguridad";
    public static final String OPERACION_CENTRAL = "operacion-central";
    public static final String SIMULACION = "simulacion-eventos";

    public static void registrar(Agent agente, String tipo, String nombre, String propiedad, String valor) {
        ServiceDescription sd = new ServiceDescription();
        sd.setType(tipo);
        sd.setName(nombre);
        sd.addProperties(new Property(propiedad, valor));

        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(agente.getAID());
        dfd.addServices(sd);

        try {
            DFService.register(agente, dfd);
            System.out.println(agente.getLocalName() + " registrado en paginas amarillas (" + tipo + ").");
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }

    public static void eliminar(Agent agente) {
        try {
            DFService.deregister(agente);
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }

    /** Retira del directorio a un agente que se cayó sin darse de baja. */
    public static void retirar(Agent solicitante, AID caido) {
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(caido);
        try {
            DFService.deregister(solicitante, dfd);
        } catch (FIPAException fe) {
            // Otro agente ya lo había retirado
        }
    }

    /** Busca los agentes que ofrecen un servicio. */
    public static List<AID> buscar(Agent agente, String tipo) {
        return buscar(agente, tipo, null);
    }

    /** Busca los agentes que ofrecen un servicio en una zona (null = cualquier zona). */
    public static List<AID> buscar(Agent agente, String tipo, String zona) {
        ServiceDescription sd = new ServiceDescription();
        sd.setType(tipo);
        if (zona != null) {
            sd.addProperties(new Property("zona", zona));
        }

        DFAgentDescription plantilla = new DFAgentDescription();
        plantilla.addServices(sd);

        List<AID> encontrados = new ArrayList<>();
        try {
            for (DFAgentDescription resultado : DFService.search(agente, plantilla)) {
                encontrados.add(resultado.getName());
            }
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
        return encontrados;
    }
}
