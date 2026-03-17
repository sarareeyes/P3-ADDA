package ejercicio3;

import java.util.List;

import us.lsi.ag.RangeIntegerData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma3 implements RangeIntegerData<Solucion3> {

    public Cromosoma3(String file) {
        Datos3.iniDatos(file);
    }

    @Override
    public ChromosomeType type() {
        return ChromosomeType.RangeInteger;
    }

    @Override
    public Integer min(Integer i) {
        return 0;
    }

    @Override
    public Integer max(Integer i) {
        // Rango: [0, m] donde m = numContenedores
        // El valor m indica "elemento no asignado a ningún contenedor"
        return Datos3.getNumContenedores();
    }

    @Override
    public Integer size() {
        // Un gen por elemento
        return Datos3.getNumElementos();
    }

    /**
     * El framework MAXIMIZA esta función.
     *
     * Objetivo: maximizar el número de contenedores llenados al 100%.
     * Se mide contando cuántos contenedores tienen carga == capacidad exacta.
     *
     * Penalizaciones:
     *   - Por tipo incompatible:          100.000 por elemento mal asignado
     *   - Por exceso de capacidad:        exceso * 1.000.000
     */
    @Override
    public Double fitnessFunction(List<Integer> value) {
        int n = Datos3.getNumElementos();
        int m = Datos3.getNumContenedores();

        int[] carga = new int[m];
        double penalizacion = 0.;

        for (int i = 0; i < n; i++) {
            int j = value.get(i);
            if (j < m) {
                // Penalizar si el elemento i no puede ir al contenedor j
                if (Datos3.getNoPuedeUbicarse(i, j)) {
                    penalizacion += 100_000.;
                } else {
                    carga[j] += Datos3.getTamElemento(i);
                }
            }
            // Si j == m: elemento no asignado, no pasa nada
        }

        // Penalizar exceso de capacidad
        for (int j = 0; j < m; j++) {
            if (carga[j] > Datos3.getTamContenedor(j)) {
                penalizacion += (carga[j] - Datos3.getTamContenedor(j)) * 1_000_000.;
            }
        }

        // Objetivo: contar contenedores llenados exactamente al 100%
        double llenos = 0.;
        for (int j = 0; j < m; j++) {
            if (carga[j] == Datos3.getTamContenedor(j)) {
                llenos += 1.;
            }
        }

        return llenos - penalizacion;
    }

    @Override
    public Solucion3 solution(List<Integer> value) {
        return Solucion3.create(value);
    }
}