package modelo;

public class Cliente {
    private String nombre;
    private String email;
    private String telefono;
    private int edad;
    private double dineroGastado;
    private int productosComprados;

    public Cliente(String nombre, String email, String telefono, int edad, double dineroGastado, int productosComprados) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.edad = edad;
        this.dineroGastado = dineroGastado;
        this.productosComprados = productosComprados;
    }

    public Cliente() {}

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public double getDineroGastado() { return dineroGastado; }
    public void setDineroGastado(double dineroGastado) { this.dineroGastado = dineroGastado; }
    public int getProductosComprados() { return productosComprados; }
    public void setProductosComprados(int productosComprados) { this.productosComprados = productosComprados; }

    @Override
    public String toString() {
        return "Cliente{" + "nombre='" + nombre + '\'' + ", email='" + email + '\'' +
                ", dineroGastado=" + dineroGastado + ", productos=" + productosComprados + '}';
    }
}