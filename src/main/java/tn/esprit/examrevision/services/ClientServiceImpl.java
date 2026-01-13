package tn.esprit.examrevision.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.examrevision.entities.Client;
import tn.esprit.examrevision.repositories.ClientRepository;

@Service
public class ClientServiceImpl implements IClientService {

    @Autowired
    private ClientRepository clientRepository;
    @Override
    public Client addClient(Client client) {
        return this.clientRepository.save(client);
    }
}
