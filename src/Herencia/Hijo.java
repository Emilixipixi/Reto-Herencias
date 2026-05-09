package Herencia;

public class Hijo extends Padre {
    private int juguetes;
 
    public Hijo(String nombre, int virtudes, int defectos, int juguetes) {
        super(nombre, virtudes, defectos);
        this.juguetes = juguetes;
    }
 
    public int getJuguetes() {
        return juguetes;
    }
 
    public void setJuguetes(int juguetes) {
        this.juguetes = juguetes;
    }
 
    @Override
    public String toString() {
        return "Hijo{" +
                "nombre='" + getNombre() + '\'' +
                ", virtudes=" + getVirtudes() +
                ", defectos=" + getDefectos() +
                ", juguetes=" + juguetes +
                ", totalAhorrado=" + getTotalAhorrado() +
                '}';
    }
 
    @Override
    public void ahorrar(double monto) {
        double montoReal = monto * 0.5;
        setTotalAhorrado(getTotalAhorrado() + montoReal);
    }
}
