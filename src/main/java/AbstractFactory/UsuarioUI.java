package AbstractFactory;

public class UsuarioUI implements InterfazUI {
    @Override
    public void mostrarMenu() {
        System.out.println(" Menu Usuario: [1] Buscar libro [2] Ver prestamos [3] Solicitar envio ");
    }
}
