package tn.esprit.examrevision.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.examrevision.entities.Client;

public interface ClientRepository extends JpaRepository<Client,Long> {
}
