public class ModuloWiFi extends ComponenteExtra {
    public ModuloWiFi(KitLaboratorio kit) {
        super(kit);
    }
    
    @Override
    public String getDescripcion() {
        return kit.getDescripcion() + " + Módulo WiFi ESP8266";
    }
    
    @Override
    public double getPrecio() {
        return kit.getPrecio() + 22000.00;
    }
}