public class Carniceria {

    private int numVisitas;
    private int numClientes;

    private Producto p1, p2, p3, p4, p5;

    public Carniceria() {
        numVisitas = 0;
        numClientes = 0;
        p1 = new Producto();
        p2 = new Producto();
        p3 = new Producto();
        p4 = new Producto();
        p5 = new Producto();
    }

    public Producto getProducto(int n) {
        switch (n) {
            case 1: return p1;
            case 2: return p2;
            case 3: return p3;
            case 4: return p4;
            case 5: return p5;
        }
        return null;
    }

    public boolean hayStock() {
        for (int i = 1; i <= 5; i++) {
            Producto p = getProducto(i);
            if (p != null && p.getStock() > 0) {
                return true;
            }
        }
        return false;
    }

    public Producto ofrecerProducto() {
        Producto p = null;
        while (p == null || p.getStock() == 0) {
            int i = (int) (Math.random()*5 + 1);
            p = getProducto(i);
        }
        return p;
    }

    public void mostrarEscaparate() {
        System.out.printf("| %-12s | %5s |\n", "-".repeat(12), "-".repeat(5));
        System.out.printf("| %-12s | %5s |\n", "Genero", "Stock");
        System.out.printf("| %-12s | %5s |\n", "-".repeat(12), "-".repeat(5));
        for (int i = 1; i <= 5; i++) {
            Producto p = getProducto(i);
            System.out.printf("| %-12s | %5d |\n", p.getNombre(), p.getStock());
        }
        System.out.printf("| %-12s | %5s |\n", "-".repeat(12), "-".repeat(5));
    }

    public void atenderClientes() {
        Producto p;
        while (hayStock()) {
            Cliente c = new Cliente();
            numVisitas++;
            p = ofrecerProducto();
            boolean b = c.comprar(p);
            if (b) { numClientes++; }
            while( b && hayStock() ) {
                p = ofrecerProducto();
                b = c.comprar(p);
            }
            System.out.println(c);
        }
    }

    public void mostrarDatosVentas() {
        System.out.printf("Visitantes que ha tenido la tienda: %d\n", numVisitas);
        System.out.printf("Clientes que han hecho alguna compra: %d\n", numClientes);
    }

}
