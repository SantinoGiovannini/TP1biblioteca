package Builder;



public class Usuario {
    private String nombre;
    private String email;
    private String direccion;
    private int Telefono;
    private String FechaDeNacimiento;

    // Constructor privado  que recibe un objeto (Builder)
    Usuario(Builder builder){
        this.nombre = builder.nombre;
        this.email = builder.email;
        this.direccion =builder.direccion;
        this.FechaDeNacimiento = builder.FechaDeNacimiento;
        this.Telefono = builder.Telefono;

    }

    public static class Builder {             // Clase estatica builder que nos sirve para ir creando el objeto paso a paso
        private String nombre;
        private String email;
        private String direccion;
        private int Telefono;
        private String FechaDeNacimiento;

        // Setters que devuelven Builder
        public Builder setNombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setFechaDeNacimiento(String FechaDeNacimiento) {
            this.FechaDeNacimiento = FechaDeNacimiento;
            return this;
        }

        public Builder setDireccion(String direccion) {
            this.direccion = direccion;
            return this;
        }

        public Builder setTelefono(int Telefono) {
            this.Telefono = Telefono;
            return this;
        }

        // Metodo que construte el objeto, usa los datos almacenados en el builder
        public Usuario build() {
            return new Usuario(this);
        }
    }


    // Getters
    public String getNombre() {
        return nombre;
    }
    public String getEmail() {
        return email;
    }
    public String getFechaNacimiento() {
        return FechaDeNacimiento;
    }
    public String getDireccion() {
        return direccion;
    }
    public int getTelefono() {
        return Telefono;
    }

    public String toString(){
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", fechaNacimiento='" + FechaDeNacimiento + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + Telefono + '\'' +
                '}';

    }


}
