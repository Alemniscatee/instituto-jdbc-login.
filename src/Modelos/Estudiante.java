package Modelos;

public class Estudiante {
    private int id;
    private String nombre;
    private String apellido;
    private String carrera;
    private int  edad;
    private double  promedio ;

    public Estudiante( String nombre, String apellido, String carrera, int edad, double promedio) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
        this.edad = edad;
        this.promedio = promedio;
    }



    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getEdad() {
        return edad;
    }

    public double getPromedio() {
        return promedio;
    }
}
