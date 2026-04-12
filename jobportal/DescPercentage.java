package jobportal;

import java.util.Comparator;

public class DescPercentage implements Comparator<Candidate> {

    @Override
    public int compare(Candidate o1, Candidate o2) {
        return -(o1.getGradper() - o2.getGradper());
    }
}