package adapter;

import domain.Covid19Pacient;
import domain.Symptom;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Covid19PacientAdapter implements InvertedIterator {
    private Covid19Pacient pacient;
    private List<Symptom> symptomsList;
    private int index;

    public Covid19PacientAdapter(Covid19Pacient pacient) {
        this.pacient = pacient;
  
        Set<Symptom> symptomSet = pacient.getSymptoms();
        this.symptomsList = new ArrayList<>(symptomSet);
    }

    @Override
    public Object previous() {
        return symptomsList.get(index--);
    }

    @Override
    public boolean hasPrevious() {
        return index >= 0;
    }

    @Override
    public void goLast() {
        index = symptomsList.size() - 1;
    }
}
