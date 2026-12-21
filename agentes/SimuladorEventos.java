package agentes;

import behaviours.SimuladorBehaviour;
import jade.core.Agent;
import utilidades.PaginasAmarillas;

/** Genera un evento aleatorio en el parque cada 5 segundos. */
public class SimuladorEventos extends Agent {

    @Override
    protected void setup() {
        System.out.println("Simulador " + getLocalName() + " listo.");
        PaginasAmarillas.registrar(this, PaginasAmarillas.SIMULACION,
                "generador-eventos-parque", "tipo", "eventos-seguridad");
        addBehaviour(new SimuladorBehaviour(this, 5000));
    }

    @Override
    protected void takeDown() {
        PaginasAmarillas.eliminar(this);
    }
}
