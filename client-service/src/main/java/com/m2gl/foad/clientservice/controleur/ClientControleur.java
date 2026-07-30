package com.m2gl.foad.clientservice.controleur;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.m2gl.foad.clientservice.client.ClientProduit;
import com.m2gl.foad.clientservice.dao.ClientBD;
import com.m2gl.foad.clientservice.dto.Produit;
import com.m2gl.foad.clientservice.entites.Client;

import java.util.List;

@RestController
@RequestMapping("/clientapi")
public class ClientControleur {

    @Autowired
    private ClientBD cbd;

    @Autowired
    private ClientProduit cp;

    @PostMapping("/clients")
    public Client ajouterClient(@RequestBody Client client) {
        return cbd.creerClient(client);
    }

    @GetMapping("/clients")
    public List<Client> obtenirClients() {
        return cbd.listerClients();
    }

    @GetMapping("/fromproduits")
    public List<Produit> recupererLesProduits() {
        return cp.listerTousProduits();
    }

}
