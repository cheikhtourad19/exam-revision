package tn.esprit.examrevision.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.examrevision.entities.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation,String> {
}
