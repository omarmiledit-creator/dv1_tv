package com.omar.tvs.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.omar.tvs.dto.TvDTO;
import com.omar.tvs.entities.Tv;
import com.omar.tvs.service.TvService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class TvRESTController {
    
    @Autowired
    TvService tvService;

    @RequestMapping(path = "all", method = RequestMethod.GET)
    public List<TvDTO> getAllTvs() {
        return tvService.getAllTvs();
    }

    @RequestMapping(value = "/getbyid/{id}", method = RequestMethod.GET)
    public TvDTO getTvById(@PathVariable("id") Long id) {
        return tvService.getTv(id);
    }

    @RequestMapping(path = "/addtv", method = RequestMethod.POST)
    public TvDTO createTv(@RequestBody TvDTO tv) {
        return tvService.saveTv(tv);
    }

    @RequestMapping(path = "/updatetv", method = RequestMethod.PUT)
    public Tv updateTv(@RequestBody TvDTO tv) {
        return tvService.updateTv(tv);
    }

    @RequestMapping(value = "/deltv/{id}", method = RequestMethod.DELETE)
    public void deleteTv(@PathVariable("id") Long id) {
        tvService.deleteTvById(id);
    }

    @RequestMapping(value = "/tvsByMarque/{idMar}", method = RequestMethod.GET)
    public List<Tv> getTvsByMarqueId(@PathVariable("idMar") Long idMar) {
        return tvService.findByMarqueIdMar(idMar);
    }

    @RequestMapping(value = "/tvsByName/{nom}", method = RequestMethod.GET)
    public List<Tv> findByNomTvContains(@PathVariable("nom") String nom) {
        return tvService.findByNomTvContains(nom);
    }
}
