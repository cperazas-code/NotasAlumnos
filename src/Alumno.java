package src;

public class Alumno {
    private String carnet;
    private String nombres;
    private String apellidos;
    private int edad;
    private int seccionId;

    public Alumno(String carnet, String nombres, String apellidos, int edad, int seccionId) {
        this.carnet = carnet;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
        this.seccionId = seccionId;
    }

    public String getCarnet() { return carnet; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public int getEdad() { return edad; }
    public int getSeccionId() { return seccionId; }

    @Override
    public String toString() {
        return carnet + " | " + nombres + " + apellidos + " | " Edad: " + edad + " | Seccion: " + seccionId;
    }
    }