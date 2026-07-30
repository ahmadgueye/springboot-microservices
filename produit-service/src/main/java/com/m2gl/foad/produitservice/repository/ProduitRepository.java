package com.m2gl.foad.produitservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.m2gl.foad.produitservice.entites.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}
