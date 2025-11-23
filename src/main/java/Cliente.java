public class Cliente {

    private String nombre;
    private String compra1, compra2, compra3;

    public Cliente() {
        nombre = Util.obtenerPalabraAleatoria(Util.PERSONAS);
    }

    public boolean comprar(Producto producto) {
        boolean b = Math.random() < 0.5;
        if (!b) {
            return false;
        }
        if (compra1 == null) {
            compra1 = producto.getNombre();
            producto.setStock(producto.getStock() - 1);
            return true;
        }else if (compra2 == null) {
            compra2 = producto.getNombre();
            producto.setStock(producto.getStock() - 1);
            return true;
        }else if (compra3 == null) {
            compra3 = producto.getNombre();
            producto.setStock(producto.getStock() - 1);
            return true;
        }
        return false;
    }


    public int totalComprasRealizadas() {
        int n = 0;
        if (compra1 != null) { n++; }
        if (compra2 != null) { n++; }
        if (compra3 != null) { n++; }
        return n;
    }

    public String toString(){
        return String.format("%s ha comprado %d productos", nombre, totalComprasRealizadas());
    }

}
