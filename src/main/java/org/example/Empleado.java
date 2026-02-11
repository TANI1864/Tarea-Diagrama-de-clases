package org.example;

public class Empleado extends Persona {

    private double salarioBase;
    private int horasTrabajadas;

    // CONSTRUCTOR
    public Empleado(String nombres, int edad, String genero,
                    double salarioBase, int horasTrabajadas) {

        super(nombres, edad, genero);
        this.salarioBase = salarioBase;
        this.horasTrabajadas = horasTrabajadas;
    }

    // GETTERS Y SETTERS
    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    // SOBRESCRIBIR MÉTODO
    @Override
    public double calcularSalario() {

        double salarioTotal = salarioBase * horasTrabajadas;

        if (horasTrabajadas > 40) {
            salarioTotal += 200; // bono
        }

        return salarioTotal;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombres='" + getNombres() + '\'' +
                ", edad=" + getEdad() +
                ", genero='" + getGenero() + '\'' +
                ", salarioTotal=" + calcularSalario() +
                '}';
    }
}
