public class DisplayLCD extends ComponenteExtra {
    public DisplayLCD(KitLaboratorio kit) {
        super(kit);
    }
    
    @Override
    public String getDescripcion() {
        return kit.getDescripcion() + " + Display LCD 16x2";
    }
    
    @Override
    public double getPrecio() {
        return kit.getPrecio() + 18000.00;
    }
}