package com.m2gl.foad.clientservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import com.m2gl.foad.clientservice.dto.Produit;

import java.util.List;

@FeignClient(name = "PRODUIT-SERVICE")
public interface ClientProduit {

    @GetMapping("/produitapi/produits")
    List<Produit> listerTousProduits();

}
