package AbstractFactory;

public interface AbstractFactory {
    InterfazUI crearUI();
    MetodoEnvio crearEnvio();
}


// Aqui implementamos metodos para que en las clases que los necesitemos lo podamos utilizar
// en este caso poder crear un Usuario y crear un envio.