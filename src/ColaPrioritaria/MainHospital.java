package ColaPrioritaria;

import java.util.PriorityQueue;

public class MainHospital {
    public static void main(String[] args){
        PriorityQueue<Persona> p = new PriorityQueue();
        Persona a = new Persona("Sebas",2,TipoPersona.MEDICO);
        Persona b = new Persona("Edwin",2,TipoPersona.CLIENTE);
        Persona c = new Persona("Juanjo",4,TipoPersona.DIRECTIVO);
        Persona d = new Persona("Majo",2,TipoPersona.CLIENTE);
        Persona e = new Persona("Leidi",1,TipoPersona.MEDICO);
        p.offer(a);
        p.offer(b);
        p.offer(c);
        p.offer(d);
        p.offer(e);

        while(!p.isEmpty()){
            System.out.println(p.poll());
        }
    }
}
