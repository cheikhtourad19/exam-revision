package tn.esprit.examrevision.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Hotel {
    @Id
    private String nomHotel;
    private String adresse;
    private int etoiles;
    @OneToMany(mappedBy = "hotel")
    private List<Chambre> chambres;

}
