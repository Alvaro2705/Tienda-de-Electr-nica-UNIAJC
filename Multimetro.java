public class Multimetro extends ComponenteExtra {
    public Multimetro(KitLaboratorio kit) {
        super(kit);
    }
    
    @Override
    public String getDescripcion() {
        return kit.getDescripcion() + " + Multímetro Digital";
    }
    
    @Override
    public double getPrecio() {
        return kit.getPrecio() + 35000.00;
    }
}