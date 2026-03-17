package src.Proyecto_Partido;

public class ProyectoPartido {

    private String equipoLocal;
    private String equipoVisitante;
    private int goLocal;
    private int golVisitante;

    public String getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(String equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public String getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(String equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public int getGoLocal() {
        return goLocal;
    }

    public void setGoLocal(int goLocal) {
        this.goLocal = goLocal;
    }

    public int getGolVisitante() {
        return golVisitante;
    }

    public void setGolVisitante(int golVisitante) {
        this.golVisitante = golVisitante;
    }

    @Override
    public String toString() {
        return equipoLocal + " " + goLocal + " - " + golVisitante + " " + equipoVisitante;
    }
}
