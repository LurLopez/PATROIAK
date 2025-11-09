package adapter;

import java.util.Comparator;
import domain.Symptom;

public class SymptomNameComparator implements Comparator<Object> {
	
	 @Override
    public int compare(Object s1, Object s2) {
        return ((Symptom)s1).getName().compareToIgnoreCase(((Symptom)s2).getName());
	 }
	
}
