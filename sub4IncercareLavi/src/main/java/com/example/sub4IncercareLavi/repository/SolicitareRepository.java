package com.example.sub4IncercareLavi.repository;

import com.example.sub4IncercareLavi.model.Solicitare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitareRepository extends JpaRepository<Solicitare, Long> {
}
