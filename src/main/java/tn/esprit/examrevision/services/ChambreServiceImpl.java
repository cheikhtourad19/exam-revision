package tn.esprit.examrevision.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.examrevision.entities.Chambre;
import tn.esprit.examrevision.entities.Hotel;
import tn.esprit.examrevision.repositories.ChambreRepository;
import tn.esprit.examrevision.repositories.HotelRepository;

import java.util.List;
@Service
public class ChambreServiceImpl implements IChambreService {
    @Autowired
    private ChambreRepository chambreRepository;
    @Autowired
    private HotelRepository hotelRepository;
    @Override
    public Chambre addAndAssignChambresToHotel(List<Chambre> chambres) {
        Hotel hotel = hotelRepository.findById("One Resort Monastir").get();
        hotel.setChambres(chambres);
        for (Chambre chambre : chambres) {
            chambre.setHotel(hotel);
        }
        hotelRepository.save(hotel);
        chambreRepository.saveAll(chambres);
        return chambres.getFirst();
    }
}
