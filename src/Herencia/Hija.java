package Herencia;

public class Hija extends Padre {
    private int muñecas;
 
    public Hija(String nombre, int virtudes, int defectos, int muñecas) {
        super(nombre, virtudes, defectos);
        this.muñecas = muñecas;
    }
 
    public int getMuñecas() {
        return muñecas;
    }
 
    public void setMuñecas(int muñecas) {
        this.muñecas = muñecas;
    }
 
    @Override
    public String toString() {
        return "Hija{" +
                "nombre='" + getNombre() + '\'' +
                ", virtudes=" + getVirtudes() +
                ", defectos=" + getDefectos() +
                ", muñecas=" + muñecas +
                ", totalAhorrado=" + getTotalAhorrado() +
                '}';
    }
}