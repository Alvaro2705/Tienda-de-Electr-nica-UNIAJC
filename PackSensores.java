public class PackSensores extends ComponenteExtra {
    public PackSensores(KitLaboratorio kit) {
        super(kit);
    }
    
    @Override
    public String getDescripcion() {
        return kit.getDescripcion() + 
               " + Pack de Sensores (temperatura, humedad, ultrasonido)";
    }
    
    @Override
    public double getPrecio() {
        return kit.getPrecio() + 25000.00;
    }
}
