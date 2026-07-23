package com.supdeco.atelier4.service;

import com.supdeco.atelier4.model.Etudiant;
import com.supdeco.atelier4.model.EtudiantDAO;

import java.util.List;

public class EtudiantService {
    private EtudiantDAO dao = new EtudiantDAO();

    public List<Etudiant> listerTous() {
        return dao.findAll();
    }

    public boolean ajouter(Etudiant e) {
        if (e.getNom() == null || e.getNom().isEmpty()) return false;
        dao.save(e);
        return true;
    }

    public void supprimer(int id) {
        dao.delete(id);
    }
}