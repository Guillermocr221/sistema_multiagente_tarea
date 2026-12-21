package agentes;

import behaviours.OperadorCentralBehaviour;
import jade.core.Agent;
import utilidades.PaginasAmarillas;

/** Recibe los reportes de los guardias y decide cómo responder. */
public class OperadorCentral extends Agent {

    @Override
    protected void setup() {
        System.out.println("Operador central " + getLocalName() + " listo.");
        PaginasAmarillas.registrar(this, PaginasAmarillas.OPERACION_CENTRAL,
                "control-central-parque", "capacidad", "coordinacion-emergencias");
        addBehaviour(new OperadorCentralBehaviour(this));
    }

    @Override
    protected void takeDown() {
        PaginasAmarillas.eliminar(this);
    }
}
