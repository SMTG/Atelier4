package com.supdeco.atelier4.model;

import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {
    private static List<Etudiant> bdd = new ArrayList<>();
    private static int compteur = 1;

    public List<Etudiant> findAll() {
        return new ArrayList<>(bdd);
    }

    public void save(Etudiant e) {
        e.setId(compteur++);
        bdd.add(e);
    }

    public void delete(int id) {
        bdd.removeIf(e -> e.getId() == id);
    }
}
