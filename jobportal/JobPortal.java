package jobportal;

import java.io.*;
import java.util.*;

public class JobPortal {

    private static final String CAND_FILE = "candidates.dat";
    private static final String COMP_FILE = "companies.dat";

    // ================= Candidate =================
    public static void saveCandidates(List<Candidate> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CAND_FILE))) {
            oos.writeObject(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Candidate> loadCandidates() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(CAND_FILE))) {
            return (List<Candidate>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // ================= Company =================
    public static void saveCompanies(List<Company> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(COMP_FILE))) {
            oos.writeObject(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Company> loadCompanies() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(COMP_FILE))) {
            return (List<Company>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // ================= Eligibility Logic =================
    public static List<Candidate> getEligibleCandidates(List<Candidate> candidates, Company comp) {
        List<Candidate> eligible = new ArrayList<>();

        for (Candidate c : candidates) {
            if (c.getYop() == comp.getEligyop() && c.getGradper() >= comp.getEligper()) {
                eligible.add(c);
            }
        }
        return eligible;
    }
}