public class Producto {

    private String nombre;
    private int stock;

    public Producto() {
        nombre = Util.obtenerPalabraAleatoria(Util.GENERO);
        stock = (int) (Math.random()*6 + 5);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}
