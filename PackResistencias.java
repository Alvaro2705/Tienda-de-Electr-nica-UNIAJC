public class PackResistencias extends ComponenteExtra {
    public PackResistencias(KitLaboratorio kit) {
        super(kit);
    }
    
    @Override
    public String getDescripcion() {
        return kit.getDescripcion() + " + Pack de Resistencias (100 unidades)";
    }
    
    @Override
    public double getPrecio() {
        return kit.getPrecio() + 8000.00;
    }
}