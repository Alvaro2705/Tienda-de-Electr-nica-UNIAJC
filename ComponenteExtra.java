public abstract class ComponenteExtra implements KitLaboratorio {
    protected KitLaboratorio kit;
    
    public ComponenteExtra(KitLaboratorio kit) {
        this.kit = kit;
    }
    
    @Override
    public abstract String getDescripcion();
    
    @Override
    public abstract double getPrecio();
}