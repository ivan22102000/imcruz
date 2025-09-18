package modelo;

/**
 * Modelo de datos para Automóvil con validaciones
 */
public class Automovil {
    private long idautomovil;
    private String marca;
    private String modelo;
    private int año;
    private String color;
    private double precio;
    private String tipoCombustible;
    private String numeroPlaca;
    private int descuento;

    // Constructor vacío
    public Automovil() {}

    // Constructor con parámetros
    public Automovil(long idautomovil, String marca, String modelo, int año, String color,
                     double precio, String tipoCombustible, String numeroPlaca, int descuento) {
        this.idautomovil = idautomovil;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.color = color;
        this.precio = precio;
        this.tipoCombustible = tipoCombustible;
        this.numeroPlaca = numeroPlaca;
        this.descuento = descuento;
    }

    // Getters y Setters con validaciones
    public long getIdautomovil() { return idautomovil; }
    public void setIdautomovil(long idautomovil) { this.idautomovil = idautomovil; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { 
        if (marca != null && !marca.trim().isEmpty()) {
            this.marca = marca.trim();
        }
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { 
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo.trim();
        }
    }

    public int getAño() { return año; }
    public void setAño(int año) { 
        if (año >= 1990 && año <= 2030) {
            this.año = año;
        }
    }

    public String getColor() { return color; }
    public void setColor(String color) { 
        if (color != null && !color.trim().isEmpty()) {
            this.color = color.trim();
        }
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { 
        if (precio >= 0) {
            this.precio = precio;
        }
    }

    public String getTipoCombustible() { return tipoCombustible; }
    public void setTipoCombustible(String tipoCombustible) { 
        if (tipoCombustible != null && !tipoCombustible.trim().isEmpty()) {
            this.tipoCombustible = tipoCombustible.trim();
        }
    }

    public String getNumeroPlaca() { return numeroPlaca; }
    public void setNumeroPlaca(String numeroPlaca) { 
        if (numeroPlaca != null && !numeroPlaca.trim().isEmpty()) {
            this.numeroPlaca = numeroPlaca.trim().toUpperCase();
        }
    }

    public int getDescuento() { return descuento; }
    public void setDescuento(int descuento) { 
        if (descuento >= 0 && descuento <= 100) {
            this.descuento = descuento;
        }
    }
    
    /**
     * Calcula el precio final con descuento aplicado
     */
    public double getPrecioConDescuento() {
        return precio - (precio * descuento / 100.0);
    }
    
    /**
     * Representación de cadena del automóvil
     */
    @Override
    public String toString() {
        return String.format("%s %s (%d) - $%.2f", marca, modelo, año, getPrecioConDescuento());
    }
    
    /**
     * Validar si los datos del automóvil son válidos
     */
    public boolean esValido() {
        return marca != null && !marca.isEmpty() &&
               modelo != null && !modelo.isEmpty() &&
               año >= 1990 && año <= 2030 &&
               precio >= 0 &&
               numeroPlaca != null && !numeroPlaca.isEmpty();
    }
}
