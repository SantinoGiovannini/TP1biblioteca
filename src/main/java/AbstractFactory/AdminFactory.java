package AbstractFactory;

public class AdminFactory implements AbstractFactory {
    @Override
    public InterfazUI crearUI() {

        return new AdminUI();
    }

    @Override
    public MetodoEnvio crearEnvio() {

        return new EnvioExpress();
    }
}

// CrearUI en este caso devuelve un objeto de tipo InterfazUI pero esta ves sera AdminUI