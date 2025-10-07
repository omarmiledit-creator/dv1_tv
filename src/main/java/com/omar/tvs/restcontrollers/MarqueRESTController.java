package com.omar.tvs.restcontrollers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.omar.tvs.entities.Marque;
import com.omar.tvs.repos.MarqueRepository;

@RestController
@RequestMapping("/api/marques")
@CrossOrigin("http://localhost:4200")
public class MarqueRESTController {

    @Autowired
    MarqueRepository marqueRepository;

    @RequestMapping(method = RequestMethod.GET)
    public Map<String, Object> getAllMarques() {
        Map<String, Object> response = new HashMap<>();
        Map<String, Object> embedded = new HashMap<>();
        embedded.put("marques", marqueRepository.findAll());
        response.put("_embedded", embedded);
        return response;
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Marque getMarqueById(@PathVariable("id") Long id) {
        return marqueRepository.findById(id).orElse(null);
    }
}
