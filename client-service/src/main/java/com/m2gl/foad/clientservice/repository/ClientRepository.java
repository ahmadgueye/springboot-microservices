package com.m2gl.foad.clientservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.m2gl.foad.clientservice.entites.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
}
