package com.m2gl.foad.produitservice.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.m2gl.foad.produitservice.entites.Produit;
import com.m2gl.foad.produitservice.repository.ProduitRepository;

import java.util.List;

@Service
public class ProduitBD {

    @Autowired
    private ProduitRepository prepo;

    public Produit creerProduit(Produit produit) {
        return prepo.save(produit);
    }

    public List<Produit> listerProduits() {
        return prepo.findAll();
    }

}
