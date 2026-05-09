package Herencia;

public class Padre {
	private String nombre;
    private int virtudes;
    private int defectos;
    private double totalAhorrado;
 
    public Padre(String nombre, int virtudes, int defectos) {
        this.nombre = nombre;
        this.virtudes = virtudes;
        this.defectos = defectos;
        this.totalAhorrado = 0.0;
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    public int getVirtudes() {
        return virtudes;
    }
 
    public void setVirtudes(int virtudes) {
        this.virtudes = virtudes;
    }
 
    public int getDefectos() {
        return defectos;
    }
 
    public void setDefectos(int defectos) {
        this.defectos = defectos;
    }
 
    public double getTotalAhorrado() {
        return totalAhorrado;
    }
 
    public void setTotalAhorrado(double totalAhorrado) {
        this.totalAhorrado = totalAhorrado;
    }
 
    public void ahorrar(double monto) {
        totalAhorrado += monto;
    }
 
    @Override
    public String toString() {
        return "Padre{" +
                "nombre='" + nombre + '\'' +
                ", virtudes=" + virtudes +
                ", defectos=" + defectos +
                ", totalAhorrado=" + totalAhorrado +
                '}';
    }
}
 


