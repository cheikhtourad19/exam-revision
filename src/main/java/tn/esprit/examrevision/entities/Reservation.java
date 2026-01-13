package tn.esprit.examrevision.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
public class Reservation {
    @Id
    private String IdReservation;
    private Date dateArrivee;
    private Date dateDepart;
    private StatutReservation statut;
    @ManyToOne
    private Client client;
    @OneToOne
    private Chambre chambre;

}
