package com.omar.tvs.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.omar.tvs.dto.TvDTO;
import com.omar.tvs.entities.Marque;
import com.omar.tvs.entities.Tv;
import com.omar.tvs.service.TvService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
public class TvController {

    @Autowired
    private TvService tvService;

    @RequestMapping("/listeTvs")
    public String listeTvs(ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {

        Page<Tv> tvs = tvService.getAllTvsParPage(page, size);
        modelMap.addAttribute("tvs", tvs);
        modelMap.addAttribute("pages", new int[tvs.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listeTvs";
    }

    @RequestMapping("/showCreate")
    public String showCreate(ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {

        List<Marque> marques = tvService.getAllMarques();
        modelMap.addAttribute("tv", new Tv());
        modelMap.addAttribute("mode", "new");
        modelMap.addAttribute("marques", marques);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formTv";
    }

    @RequestMapping("/saveTv")
    public String saveTv(@Valid @ModelAttribute("tv") TvDTO tv,
                         BindingResult bindingResult,
                         @RequestParam(name = "dateCreation", defaultValue = "") String dateStr,
                         @RequestParam(name = "page", defaultValue = "0") int page,
                         @RequestParam(name = "size", defaultValue = "5") int size,
                         ModelMap modelMap) throws ParseException {

        // Conversion de la date
        if (!dateStr.isEmpty()) {
            try {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                dateFormat.setLenient(false);
                Date dateCreation = dateFormat.parse(dateStr);
                tv.setDateCreation(dateCreation);
            } catch (ParseException e) {
                bindingResult.rejectValue("dateCreation", "error.tv", "Format de date invalide (yyyy-MM-dd)");
            }
        }

        List<Marque> marques = tvService.getAllMarques();
        modelMap.addAttribute("marques", marques);
        modelMap.addAttribute("mode", tv.getIdTv() == null ? "new" : "edit");
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);

        if (bindingResult.hasErrors()) {
            return "formTv";
        }

        tvService.saveTv(tv);
        return "redirect:/listeTvs?page=" + page + "&size=" + size;
    }

    @RequestMapping("/supprimerTv")
    public String supprimerTv(@RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {
        tvService.deleteTvById(id);
        return "redirect:/listeTvs?page=" + page + "&size=" + size;
    }

    @RequestMapping("/modifierTv")
    public String editerTv(@RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            ModelMap modelMap) {

        TvDTO tv = tvService.getTv(id);
        List<Marque> marques = tvService.getAllMarques();
        modelMap.addAttribute("tv", tv);
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("marques", marques);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formTv";
    }

    @GetMapping("/accessDenied")
    public String error() {
        return "accessDenied";
    }
}
