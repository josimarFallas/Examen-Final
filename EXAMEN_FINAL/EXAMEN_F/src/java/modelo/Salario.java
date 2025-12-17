package modelo;

public class Salario {
    private int mes;
    private int anio;
    private double salarioBruto;

    public Salario(int mes, int anio, double salarioBruto) {
        this.mes = mes;
        this.anio = anio;
        this.salarioBruto = salarioBruto;
    }

    public int getMes() { return mes; }
    public int getAnio() { return anio; }
    public double getSalarioBruto() { return salarioBruto; }
}