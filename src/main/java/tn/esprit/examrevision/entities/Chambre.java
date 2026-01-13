package tn.esprit.examrevision.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Chambre {

    @Id
    private String numeroChambre;
    private TypeChambre typeChambre;
    private double prixNuit;
    @ManyToOne
    private Hotel hotel;

    @OneToOne(mappedBy = "chambre")
    private Reservation reservation;
}
