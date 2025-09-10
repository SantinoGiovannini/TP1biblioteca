package AbstractFactory;

public class EnvioExpress implements MetodoEnvio {
    @Override
    public void enviar(String libro) {
        System.out.println(" El libro '" + libro + "' sera enviado en modalidad EXPRESS (24hs). ");
    }
}
