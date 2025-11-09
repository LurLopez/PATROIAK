package adapter;

import java.util.Comparator;
import domain.Symptom;

public class SymptomSeverityComparator implements Comparator<Object>{
	
	 @Override
    public int compare(Object s1, Object s2) {
        return Double.compare(((Symptom) s1).getSeverityIndex(), ((Symptom)s2).getSeverityIndex());
    }
	
}
