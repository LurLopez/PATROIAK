package iterator;

import java.util.Iterator;

import adapter.Covid19PacientAdapter;
import adapter.Sorting;
import adapter.SymptomNameComparator;
import adapter.SymptomSeverityComparator;
import domain.Covid19Pacient;
import domain.Symptom;

public class Main {

    public static void main(String[] args) {

        Covid19Pacient p = new Covid19Pacient("Ane", 29);
        p.addSymptom(new Symptom("s1", 10, 10), 1);
        p.addSymptom(new Symptom("s2", 10, 10), 2);
        p.addSymptom(new Symptom("s3", 10, 10), 3);
        p.addSymptom(new Symptom("s4", 10, 10), 4);
        p.addSymptom(new Symptom("s5", 10, 10), 5);

        Covid19PacientAdapter adapter = new Covid19PacientAdapter(p);
        SymptomNameComparator nameComparator = new SymptomNameComparator();
        SymptomSeverityComparator severityComparator = new SymptomSeverityComparator();

        System.out.println("=== Sintomak IZENAREN arabera ordenatuta ===");
        Iterator it1 = Sorting.sortedIterator(adapter, nameComparator);
        while (it1.hasNext()) {
            Symptom s = (Symptom) it1.next();
            System.out.println(s.getName() + " - " + s.getSeverityIndex());
        }

        // 4. Sintomak larritasunaren arabera ordenatu
        System.out.println("\n=== Sintomak LARRITASUNAREN arabera ordenatuta ===");
        Iterator it2 = Sorting.sortedIterator(adapter, severityComparator);
        while (it2.hasNext()) {
            Symptom s = (Symptom) it2.next();
            System.out.println(s.getName() + " - " + s.getSeverityIndex());
        }
    }
}

