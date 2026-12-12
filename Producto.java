import java.math.BigDecimal;
import java.math.RoundingMode;

public class Producto {
    private int id, stock;
    private BigDecimal precio;
    private String nombre, marca, categoria;

    public Producto(int id, String nombre, String marca, String categoria, BigDecimal precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio.setScale(2, RoundingMode.HALF_UP);
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getMarca() { return marca; }
    public String getCategoria() { return categoria; }
    public BigDecimal getPrecio() { return precio; }
    public int getStock() { return stock; }

    public Object[] aFila() {
        return new Object[] { id, nombre, marca, categoria, precio.toPlainString(), stock };
    }
}