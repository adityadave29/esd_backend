package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.mapped.Specialisation;
import com.coursereg.coursereg.repository.SpecialisationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class SpecialisationController {

    @Autowired
    private SpecialisationRepository specialisationRepository;

    @GetMapping({"/api/specialisations", "/api/specialisations/"})
    public List<Specialisation> getAllSpecialisations() {
        return specialisationRepository.findAll();
    }
}
