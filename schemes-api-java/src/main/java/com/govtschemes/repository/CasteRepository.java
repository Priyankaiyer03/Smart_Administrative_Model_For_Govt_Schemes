package com.govtschemes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.govtschemes.entity.Caste;

@Repository
public interface CasteRepository extends JpaRepository<Caste, Integer> {
}
