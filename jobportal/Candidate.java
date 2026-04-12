package jobportal;

import java.io.Serializable;

public class Candidate implements Serializable {
    private int id;
    private String name;
    private int yop;
    private int gradper;

    public Candidate(int id, String name, int yop, int gradper) {
        this.id = id;
        this.name = name;
        this.yop = yop;
        this.gradper = gradper;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getYop() { return yop; }
    public int getGradper() { return gradper; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", YOP: " + yop + ", %: " + gradper;
    }
}
