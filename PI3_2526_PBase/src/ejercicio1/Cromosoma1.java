package ejercicio1;

import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.BinaryData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma1 implements BinaryData<Solucion1> {
	public Cromosoma1(String file) {
		Datos1.iniDatos(file);
	}

	@Override
	public ChromosomeType type() {
		// TODO Cromosoma de tipo binario
		return ChromosomeType.Binary;
	}
	
	@Override
	public Integer size() {
		// TODO Tantos genes como candidatos
		return Datos1.getNumCandidatos();
	}

	@Override
	public Double fitnessFunction(List<Integer> value) {
		Double objetivo=0.;
		Double error1=0.;
		Double error2=0.;
		Double error3=0.;
		
		//goal section
		for(int i=0; i< value.size();i++) if(value.get(i)==1) objetivo+= Datos1.getValoracion(i);
		
		// 1. Cubrir cada cualidad j con al menos un candidato
		for(int j=0;j<Datos1.getNumCualidades();j++) {
			int cuentaCualidad=0;
			for(int i=0;i<value.size();i++) if(value.get(i)==1&&Datos1.getTieneCualidad(i, j)) cuentaCualidad++;
			//if(cuentaCualidad<1) error+=1.;
			error1+=AuxiliaryAg.distanceToGeZero(cuentaCualidad-1.);
			
		}
		
		// 2. No superar el presupuesto máximo
		int cuentaPresupuesto=0;
		for(int i=0;i<value.size();i++)	if(value.get(i)==1) cuentaPresupuesto+=Datos1.getSueldoMin(i);
		//if(cuentaPresupuesto>Datos1.getPresupuestoMax()) error+= cuentaPresupuesto-Datos1.getPresupuestoMax();
		error2 += AuxiliaryAg.distanceToGeZero(Datos1.getPresupuestoMax()-cuentaPresupuesto*1.);
		
		// 3. Si i y k son incompatibles, solo uno puede ser elegido
		for(int i=0;i<value.size();i++) {
			if(value.get(i)==1) for(int k=i+1;k<value.size();k++) if(value.get(k)==1&&Datos1.getSonIncompatibles(i,k)) {
				error3+=AuxiliaryAg.distanceToGeZero(1.-(value.get(i)+value.get(k)));
			}
		}
		
		double error=error1+error2+error3;
		return objetivo-(1000000*error);
	}
	
	@Override
	public Solucion1 solution(List<Integer> value) {
		return Solucion1.create(value);
	}

}