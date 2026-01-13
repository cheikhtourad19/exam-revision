package tn.esprit.examrevision.repositories;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.examrevision.entities.Hotel;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel,String> {
    List<Hotel> findByEtoiles(int etoiles, Sort sort);
}
