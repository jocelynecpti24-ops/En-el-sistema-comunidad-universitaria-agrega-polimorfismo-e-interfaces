package org.example.modelo;

public class Profesor extends PersonaUT implements Ensenador, Evaluador {
    private int numExpediente;
    private String puesto;
    private double sueldo;


    public Profesor() {
    }


    public Profesor(int numExpediente, String nombre, String curp, String puesto, double sueldo) {
        super(nombre, curp);
        this.numExpediente = numExpediente;
        this.puesto = puesto;
        this.sueldo = sueldo;
    }

    public int getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(int numExpediente) {
        this.numExpediente = numExpediente;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String mostrarTipoPersona() {
        return "Profesor";
    }

    @Override
    public String ensenar() {
        return getNombre() + " está enseñando.";
    }

    @Override
    public String evaluar() {
        return getNombre() + " está evaluando a sus alumnos.";
    }

    @Override
    public String toString() {
        return "Profesor [Expediente=" + numExpediente + ", " + super.toString() +
                ", Puesto=" + puesto + ", Sueldo=$" + sueldo + "]";
    }
}
