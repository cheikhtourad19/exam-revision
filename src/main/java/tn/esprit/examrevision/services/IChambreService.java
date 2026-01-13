package tn.esprit.examrevision.services;

import tn.esprit.examrevision.entities.Chambre;

import java.util.List;

public interface IChambreService {
     Chambre addAndAssignChambresToHotel (List<Chambre> chambres);
}
