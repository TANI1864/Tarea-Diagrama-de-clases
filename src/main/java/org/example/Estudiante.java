package org.example;

public class Estudiante extends Persona {

    private String carrera;
    private double promedio;

    // CONSTRUCTOR
    public Estudiante(String nombres, int edad, String genero,
                      String carrera, double promedio) {

        super(nombres, edad, genero);
        this.carrera = carrera;
        this.promedio = promedio;
    }

    // GETTERS Y SETTERS
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    // MÉTODO PROPIO
    public String verificarAprobacion() {

        if (promedio >= 3.0) {
            return "Aprobó";
        } else {
            return "Reprobó";
        }
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombres='" + getNombres() + '\'' +
                ", edad=" + getEdad() +
                ", genero='" + getGenero() + '\'' +
                ", carrera='" + carrera + '\'' +
                ", promedio=" + promedio +
                ", estado='" + verificarAprobacion() + '\'' +
                '}';
    }
}
