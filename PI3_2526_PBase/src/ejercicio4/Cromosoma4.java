package ejercicio4;

import java.util.List;
import java.util.stream.IntStream;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.PermutationData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma4 implements PermutationData<Solucion4> {
	public Cromosoma4(String file) {
		Datos4.iniDatos(file); 
	}

	private Double getTotalEffort(List<Integer> value) {
		return IntStream.range(0, value.size()).boxed()
				.mapToDouble(j->Datos4.esfuerzo(j, (j+1)%value.size()))
				.sum();
		
	}
	private Double getTotalTime(List<Integer> value) {
		return IntStream.range(0, value.size()).boxed()
				.mapToDouble(i->Datos4.tiempo(i, (i+1)%value.size()))
				.sum();
		
	}
	private Long getMonumentsConsecutive(List<Integer> value) {
		return IntStream.range(0, value.size()).boxed()
				.filter(k->Datos4.sonMonumentos(k, (k+1)%value.size()) )
				.count();
		
	}
	
	@Override
	public ChromosomeType type() {
		return ChromosomeType.Permutation;
	}
	
	@Override
	public Integer size() {
		return Datos4.N;
	}
	public Integer min() {
		return 0;
	}
	public Integer max() {
		return Datos4.N;
	}

	@Override
	public Double fitnessFunction(List<Integer> value) {
		double t= AuxiliaryAg.distanceToLeZero(getTotalTime(value)-Datos4.maxTime);
		double m= AuxiliaryAg.distanceToGeZero((double) (getMonumentsConsecutive(value)-2));
		return -getTotalEffort(value)-10000*(t+m);
	}

	@Override
	public Solucion4 solution(List<Integer> value) {
		return Solucion4.create(value);
	}

}