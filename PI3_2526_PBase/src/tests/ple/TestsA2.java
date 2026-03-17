package tests.ple;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import us.lsi.gurobi.GurobiLp;
import us.lsi.gurobi.GurobiSolution;
import us.lsi.solve.AuxGrammar;
import ejercicio2.Datos2;

public class TestsA2 {
	public static void main(String[] args) throws IOException {
		Locale.setDefault(Locale.of("es", "ES"));
		for(Integer i: List.of(1, 2, 3)) { // indique los tests a realizar
			Datos2.iniDatos("datos_entrada/ejercicio2/DatosEntrada"+i+".txt");
			AuxGrammar.generate(Datos2.class,"modelos/Alternativa2.lsi","lp/Alternativa2-"+i+".lp");
			
			Optional<GurobiSolution> solucion = GurobiLp.gurobi("lp/Alternativa2-"+i+".lp");
			if (solucion.isPresent()) {				
				System.out.println(solucion.get().toString((vble, valor)-> valor>0));
			} else {
				System.out.println("\n\n*****Modelo sin solución****");
			}
		}
	}
	

}
