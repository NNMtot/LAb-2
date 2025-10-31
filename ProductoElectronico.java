
public class ProductoElectronico extends Producto {

    private int mesesGarantia;

    public ProductoElectronico(String codigo, String nombre, double precio, int mesesGarantia, int stock) {
        super(codigo, nombre, precio, stock);
        setMesesGarantia(mesesGarantia);
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }


    public void setMesesGarantia(int meses) {
        if (meses < 0) {
            throw new IllegalArgumentException("Los meses de garantía no pueden ser negativos.");
        }
        this.mesesGarantia = meses;
    }

    @Override
    protected String getDetalleBase() {
        return super.getDetalleBase() + ", Meses de Garantía: " + mesesGarantia;
    }
}
