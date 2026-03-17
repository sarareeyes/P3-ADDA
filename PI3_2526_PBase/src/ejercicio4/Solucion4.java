package ejercicio4;

import java.util.List;
import java.util.stream.Collectors;

import us.lsi.common.List2;

public class Solucion4 {

    public static Solucion4 create(List<Integer> ls) {
        return new Solucion4(ls);
    }

    private String camino, txt;
    private Double totalTime, totalEffort;
    private Double avgTime, avgEffort, monCons;

    private Solucion4(List<Integer> ls) {
    	txt = "";
         List<Integer> aux = List2.addLast(ls, ls.getFirst());
        
    	camino = aux.stream().map(i -> Datos4.getVertex(i)+"")
        	.collect(Collectors.joining(" ->\n\t", "Recorrido:\n\t", ""));
        	
    	 totalTime = 0.;
    	    totalEffort = 0.;
    	    monCons = 0.;

    	    for(int i=0;i<ls.size();i++) {
    	        Integer v1 = ls.get(i);
    	        Integer v2 = ls.get((i+1)%ls.size());

    	        totalTime += Datos4.tiempo(v1,v2);			
    	        totalEffort += Datos4.esfuerzo(v1,v2);

    	        if(Datos4.sonMonumentos(v1,v2)) {
    	            monCons++;
    	        }
    	    }

    	    avgTime = totalTime / ls.size();
    	    avgEffort = totalEffort / ls.size();
     }

	@Override
    public String toString() {
    	String s1 = String.format("\nTiempos (total/medio/maximo): %.1f / %.1f / %.1f", totalTime, avgTime, Datos4.maxTime);
    	String s2 = String.format("\nEsfuerzos (total/medio): %.1f / %.1f", totalEffort, avgEffort);
    	String s3 = String.format("\nNº de lugares con monumento consecutivos a otro con monumento: %d", monCons.intValue());
        return txt+camino+s1+s2+s3;
    }
	

}
