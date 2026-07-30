package com.m2gl.foad.clientservice.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.m2gl.foad.clientservice.entites.Client;
import com.m2gl.foad.clientservice.repository.ClientRepository;

import java.util.List;

@Service
public class ClientBD {

    @Autowired
    private ClientRepository crepo;

    public Client creerClient(Client client) {
        return crepo.save(client);
    }

    public List<Client> listerClients() {
        return crepo.findAll();
    }

}
