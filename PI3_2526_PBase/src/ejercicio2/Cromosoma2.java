package ejercicio2;

import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.RangeIntegerData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma2 implements RangeIntegerData<Solucion2> {
	public Cromosoma2(String file) {
		Datos2.iniDatos(file); 
	}
	

	@Override
	public ChromosomeType type() {
		return ChromosomeType.RangeInteger;
	}
	
	@Override
	public Integer size() {
		return Datos2.getNumProductos();
	}

	@Override
	public Double fitnessFunction(List<Integer> value) {
		double tiempoProdTotal = 0.;
	    double tiempoElabTotal = 0.;
	    double objetivo=0.;
	    double error1=0.;
	    double error2=0.;
	    double error3=0.;
		
		for (int i = 0; i < value.size(); i++) {
	        int unidades = value.get(i);
	        if (unidades > 0) {
	            objetivo += unidades * Datos2.getPrecioProd(i);
	            tiempoProdTotal += unidades * Datos2.getTiempoProdProd(i);
	            tiempoElabTotal += unidades * Datos2.getTiempoElabProd(i);
	          //3. Para cada producto i, no se puede superar el número de unidades que se pueden producir en una semana m[i]
				error3+=AuxiliaryAg.distanceToGeZero(1.* (Datos2.getUnidsSemanaProd(i)-unidades));
	        }
	    }
		
		// 1. No se puede superar el tiempo total de elaboración manual B
		error1+=AuxiliaryAg.distanceToGeZero(1.*(Datos2.getTiempoElabTotal()-tiempoElabTotal));
		//2. No se puede superar el tiempo total de producción A
		error2+=AuxiliaryAg.distanceToGeZero(1.*(Datos2.getTiempoProdTotal()-tiempoProdTotal));
		
		//maximizar ingresos totales
		return objetivo-(10000.*(error1+error2+error3));
	}

	@Override
	public Solucion2 solution(List<Integer> value) {
		return Solucion2.create(value);
	}

	
	@Override
	public Integer max(Integer i) {
		Integer A = Datos2.getTiempoProdTotal();
		Integer B = Datos2.getTiempoElabTotal();
		return Datos2.getMaxUnidadesPosibles(i, A, B) + 1;
		//comprueba que si solo cromosoma i no superaria tiempos de Prod ni Elab
	}

	@Override
	public Integer min(Integer i) {
		return 0;
	}

}