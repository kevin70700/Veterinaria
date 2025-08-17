package co.edu.uniquindio.poo.veterinaria1.model;

public class Tratamiento {
    private String medicamento;
    private int cantidad;
    private int dosis;

    public Tratamiento(String medicamento, int cantidad, int dosis) {
        this.medicamento = medicamento;
        this.cantidad = cantidad;
        this.dosis = dosis;
    }

    public String getMedicamento() { return medicamento; }
    public void setMedicamento(String medicamento) { this.medicamento = medicamento; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public int getDosis() { return dosis; }
    public void setDosis(int dosis) { this.dosis = dosis; }

    @Override
    public String toString() {
        return medicamento + " (cant=" + cantidad + ", dosis=" + dosis + ")";
    }
}