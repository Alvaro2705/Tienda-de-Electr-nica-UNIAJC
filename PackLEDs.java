public class PackLEDs extends ComponenteExtra {
    public PackLEDs(KitLaboratorio kit) {
        super(kit);
    }
    
    @Override
    public String getDescripcion() {
        return kit.getDescripcion() + " + Pack de LEDs (20 unidades, colores variados)";
    }
    
    @Override
    public double getPrecio() {
        return kit.getPrecio() + 6000.00;
    }
}