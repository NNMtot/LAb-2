
public class ProductoAlimenticio extends Producto {

    private String fechaCaducidad;


    public ProductoAlimenticio(String codigo, String nombre, double precio, String fechaCaducidad,int stock) throws InventarioException {
        super(codigo, nombre, precio,stock);
        setFechaCaducidad(fechaCaducidad);
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }


    public void setFechaCaducidad(String fecha) throws InventarioException {
        // Simulación de validación: fechas <= "2024-01-01" se consideran caducadas
        if (fecha.compareTo("2024-01-01") <= 0) {
            throw new InventarioException("El producto está caducado.");
        }
        this.fechaCaducidad = fecha;
    }

    @Override
    protected String getDetalleBase() {
        return super.getDetalleBase() + ", Fecha de Caducidad: " + fechaCaducidad;
    }
}
