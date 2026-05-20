package ColaPrioritariaSencilla;

public class Paciente implements Comparable<Paciente>{
    private String nombre;
    private Estado estado;
    private int turno;

    public Paciente(String nombre, Estado estado, int turno) {
        this.nombre = nombre;
        this.estado = estado;
        this.turno = turno;
    }
    @Override
    public int compareTo(Paciente p){
        if(this.estado == p.estado){
            return this.turno-p.turno;
        }
        if(this.estado == Estado.URGENTE && p.estado != Estado.URGENTE){
            return -1;
        }
        return 1;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + nombre + '\'' +
                ", estado=" + estado +
                ", turno=" + turno +
                '}';
    }
}
