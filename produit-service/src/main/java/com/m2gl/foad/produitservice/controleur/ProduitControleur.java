package com.m2gl.foad.produitservice.controleur;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.m2gl.foad.produitservice.dao.ProduitBD;
import com.m2gl.foad.produitservice.entites.Produit;

import java.util.List;

@RestController
@RequestMapping("/produitapi")
public class ProduitControleur {

    @Autowired
    private ProduitBD pbd;

    @PostMapping("/produits")
    public Produit ajouterProduit(@RequestBody Produit produit) {
        return pbd.creerProduit(produit);
    }

    @GetMapping("/produits")
    public List<Produit> obtenirProduits() {
        return pbd.listerProduits();
    }

}
