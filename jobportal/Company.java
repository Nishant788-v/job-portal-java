package jobportal;

import java.io.Serializable;

public class Company implements Serializable {
    private int compid;
    private String compname;
    private int eligyop;
    private int eligper;

    public Company(int compid, String compname, int eligyop, int eligper) {
        this.compid = compid;
        this.compname = compname;
        this.eligyop = eligyop;
        this.eligper = eligper;
    }

    public int getCompid() { return compid; }
    public String getCompname() { return compname; }
    public int getEligyop() { return eligyop; }
    public int getEligper() { return eligper; }

    @Override
    public String toString() {
        return "Company: " + compname + " | YOP: " + eligyop + " | Min %: " + eligper;
    }
}