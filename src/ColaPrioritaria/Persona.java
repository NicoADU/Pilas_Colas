package ColaPrioritaria;

import java.util.Random;

public class Persona implements Comparable<Persona>{

    private String nombre;
    private TipoPersona tipoPersona;
    private int gravedad;

    public Persona(String nombre,int gravedad, TipoPersona tipoPersona){
        this.nombre = nombre;
        this.gravedad = gravedad;
        this.tipoPersona = tipoPersona;
    }

    private static  final Random random = new Random();

    @Override
    public int compareTo(Persona p){
        if(this.gravedad != p.gravedad){
            return p.gravedad - this.gravedad;
        }
            if(this.tipoPersona == TipoPersona.MEDICO && p.tipoPersona != TipoPersona.MEDICO)
            {return -1;}
            if(p.tipoPersona == TipoPersona.MEDICO && this.tipoPersona != TipoPersona.MEDICO){
                return 1;
            }
            if(this.tipoPersona == TipoPersona.CLIENTE && p.tipoPersona != TipoPersona.CLIENTE){
                return -1;
            }
            if(p.tipoPersona == TipoPersona.CLIENTE && this.tipoPersona != TipoPersona.CLIENTE){
                return 1;
            }
            else {
                return random.nextInt(2) == 0 ? -1 : 1;
            }
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", tipoPersona=" + tipoPersona +
                ", gravedad=" + gravedad +
                '}';
    }
}
