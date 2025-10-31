public class Protoboard extends ComponenteExtra {
    public Protoboard(KitLaboratorio kit) {
        super(kit);
    }
    
    @Override
    public String getDescripcion() {
        return kit.getDescripcion() + " + Protoboard 830 puntos";
    }
    
    @Override
    public double getPrecio() {
        return kit.getPrecio() + 12000.00;
    }
}