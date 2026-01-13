package tn.esprit.examrevision.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.examrevision.entities.Chambre;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre,String> {
}
