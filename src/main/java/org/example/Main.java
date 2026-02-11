package org.example;

public class Main {

    public static void main(String[] args) {

        Empleado empleado = new Empleado(
                "Carlos Perez",
                30,
                "Masculino",
                50,
                45
        );

        Estudiante estudiante = new Estudiante(
                "Ana Lopez",
                20,
                "Femenino",
                "Ingeniería",
                4.2
        );

        System.out.println(empleado);
        System.out.println(estudiante);
    }
}
