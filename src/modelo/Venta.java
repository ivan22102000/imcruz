package modelo;

public class Venta {
    private int id;
    private int clienteId;
    private long automovilId;
    private String fecha;
    private double monto;
    private String metodoPago;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
    public long getAutomovilId() { return automovilId; }
    public void setAutomovilId(long automovilId) { this.automovilId = automovilId; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
}
