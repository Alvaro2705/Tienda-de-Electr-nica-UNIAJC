public class KitBasico implements KitLaboratorio {
    @Override
    public String getDescripcion() {
        return "Kit Básico de Electrónica (cables, cautín, pasta)";
    }
    
    @Override
    public double getPrecio() {
        return 25000.00;  // COP
    }
}