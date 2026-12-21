package agentes;

import behaviours.GuardiaBehaviour;
import jade.core.Agent;
import utilidades.PaginasAmarillas;

/** Vigila una zona del parque, indicada como argumento: GuardiaAgent(T-Rex). */
public class GuardiaAgent extends Agent {

    @Override
    protected void setup() {
        Object[] args = getArguments();
        String zona = (args != null && args.length > 0) ? args[0].toString().trim() : "General";

        System.out.println("Guardia " + getLocalName() + " listo. Zona: " + zona);
        PaginasAmarillas.registrar(this, PaginasAmarillas.SEGURIDAD, "guardia-parque", "zona", zona);
        addBehaviour(new GuardiaBehaviour(this));
    }

    @Override
    protected void takeDown() {
        PaginasAmarillas.eliminar(this);
    }
}
