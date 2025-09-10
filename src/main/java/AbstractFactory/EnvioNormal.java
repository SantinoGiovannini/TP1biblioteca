package AbstractFactory;

public class EnvioNormal implements MetodoEnvio {
    @Override
    public void enviar(String libro) {
        System.out.println(" El libro '" + libro + "' sera enviado en modalidad NORMAL (3-5 dias). ");
    }
}