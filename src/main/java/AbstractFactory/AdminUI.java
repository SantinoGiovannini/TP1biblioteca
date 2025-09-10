package AbstractFactory;

public class AdminUI implements InterfazUI {
    @Override
    public void mostrarMenu() {
        System.out.println(" Menu Admin: [1] Gestionar usuarios [2] Gestionar libros [3] Reportes ");
    }
}
