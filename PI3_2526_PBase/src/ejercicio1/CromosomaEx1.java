package ejercicio1;

import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.BinaryData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class CromosomaEx1 implements BinaryData<List<Integer>>{

	@Override
	public Integer size() {
		return Datos1.getNumCandidatos();
	}

	@Override
	public Double fitnessFunction(List<Integer> value) {
		Double objetivo=0.;
		Double error1=0.;
		Double error2=0.;
		Double error3=0.;
		
		// 1. Cubrir todas las cualidades
		for(int j=0; j<Datos1.getNumCualidades();j++) {
			double cuentaCualidad=0.;
			for(int i=0; i<value.size();i++) if(value.get(i)==1&&Datos1.getTieneCualidad(value.get(i), j)) cuentaCualidad++;
			error1+= AuxiliaryAg.distanceToGeZero(cuentaCualidad-1.);
		}
		// 2. Suma de sueldos no supere presupuesto
		// 3. Suma valoraciones > 49
		// minimizar nº de empleados contratan
		
		return null;
	}


	@Override
	public ChromosomeType type() {
		// TODO Auto-generated method stub
		return ChromosomeType.Binary;
	}

	@Override
	public List<Integer> solution(List<Integer> value) {
		// TODO Auto-generated method stub
		return value;
	}

}
