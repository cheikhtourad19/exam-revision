package tn.esprit.examrevision.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.examrevision.entities.Hotel;
import tn.esprit.examrevision.services.HotelServiceImpl;

@RestController("hotel")
public class HotelController {
    @Autowired
    private HotelServiceImpl hotelService;
    @GetMapping(value = "/initHotel")
    public void initHotel(){
        Hotel hotel1 = new Hotel();
        hotel1.setNomHotel("One Resort Monastir ");
        hotel1.setAdresse("Route Touristique, Skanes, Monastir ");
        hotel1.setEtoiles(5);
        Hotel hotel2 = new Hotel();
        hotel2.setNomHotel("Résidence du Soleil");
        hotel2.setAdresse("25 avenue du Lac, 74000 Annecy");
        hotel2.setEtoiles(3);

        this.hotelService.addHotel(hotel1);
        this.hotelService.addHotel(hotel2);
    }
    @PostMapping
    public void addHotel(Hotel hotel){

    }
}
