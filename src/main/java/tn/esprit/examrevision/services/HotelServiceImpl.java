package tn.esprit.examrevision.services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.examrevision.entities.Hotel;
import tn.esprit.examrevision.repositories.HotelRepository;

@Service
public class HotelServiceImpl implements IHotelService{
    @Autowired
    private HotelRepository hotelRepository;
    @Override
    public Hotel addHotel(Hotel hotel) {
        return this.hotelRepository.save(hotel);
    }
}
