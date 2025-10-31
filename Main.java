public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("TIENDA DE ELECTRÓNICA UNIAJC");
        System.out.println("Materiales para Electricidad Digital");
        System.out.println("========================================\n");
        
        // Escenario 1: Estudiante comprando para Práctica 1
        // "Circuitos Básicos con LEDs"
        System.out.println("--- COMPRA 1: Práctica de Circuitos Básicos ---");
        KitLaboratorio kit1 = new KitBasico();
        kit1 = new PackResistencias(kit1);
        kit1 = new PackLEDs(kit1);
        kit1 = new Protoboard(kit1);
        imprimirTicket(kit1, "Juan Pérez");
        
        // Escenario 2: Estudiante comprando para Práctica 2
        // "Programación Arduino con Sensores"
        System.out.println("\n--- COMPRA 2: Práctica Arduino ---");
        KitLaboratorio kit2 = new KitArduino();
        kit2 = new PackSensores(kit2);
        kit2 = new DisplayLCD(kit2);
        kit2 = new Protoboard(kit2);
        imprimirTicket(kit2, "María González");
        
        // Escenario 3: Estudiante comprando para Proyecto Final
        // "Sistema IoT con Raspberry Pi"
        System.out.println("\n--- COMPRA 3: Proyecto Final IoT ---");
        KitLaboratorio kit3 = new KitRaspberryPi();
        kit3 = new ModuloWiFi(kit3);
        kit3 = new PackSensores(kit3);
        kit3 = new DisplayLCD(kit3);
        imprimirTicket(kit3, "Carlos Rodríguez");
        
        // Escenario 4: Estudiante completando su kit
        // Necesita solo componentes adicionales
        System.out.println("\n--- COMPRA 4: Componentes Adicionales ---");
        KitLaboratorio kit4 = new KitBasico();
        kit4 = new Multimetro(kit4);
        kit4 = new PackResistencias(kit4);
        imprimirTicket(kit4, "Ana Martínez");
        
        // Escenario 5: Kit completo profesional
        System.out.println("\n--- COMPRA 5: Kit Profesional Completo ---");
        KitLaboratorio kit5 = new KitArduino();
        kit5 = new PackResistencias(kit5);
        kit5 = new PackLEDs(kit5);
        kit5 = new PackSensores(kit5);
        kit5 = new Protoboard(kit5);
        kit5 = new Multimetro(kit5);
        kit5 = new DisplayLCD(kit5);
        kit5 = new ModuloWiFi(kit5);
        imprimirTicket(kit5, "Luis Fernández");
        
        System.out.println("\n========================================");
        System.out.println("¡Gracias por comprar en UNIAJC!");
        System.out.println("Ahorra tiempo, compra en tu universidad");
        System.out.println("========================================");
    }
    
    private static void imprimirTicket(KitLaboratorio kit, String estudiante) {
        System.out.println("Estudiante: " + estudiante);
        System.out.println("\nCONTENIDO DEL KIT:");
        System.out.println(kit.getDescripcion());
        System.out.println("\nPRECIO TOTAL: $" + 
                         String.format("%,.0f", kit.getPrecio()) + " COP");
        System.out.println("---");
    }
}