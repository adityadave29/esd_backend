package com.coursereg.coursereg.repository;

import com.coursereg.coursereg.mapped.Specialisation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpecialisationRepository extends JpaRepository<Specialisation, Long> {
    Optional<Specialisation> findByCode(String code);
}
