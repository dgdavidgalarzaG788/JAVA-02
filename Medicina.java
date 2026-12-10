public class Medicina {
    private String codigo;
    private String nombre;
    private String laboratorio;
    private double precio;
    private int cantidad;

    public Medicina(String codigo, String nombre, String laboratorio, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }
}