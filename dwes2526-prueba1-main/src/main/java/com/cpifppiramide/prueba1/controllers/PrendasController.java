package com.cpifppiramide.prueba1.controllers;

import com.cpifppiramide.prueba1.dao.DAOFactory;
import com.cpifppiramide.prueba1.entidades.Prenda;
import com.cpifppiramide.prueba1.entidades.TipoPrenda;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PrendasController {

    @RequestMapping("/prendas")
    String prendas(Model model){
        model.addAttribute("prendas",DAOFactory.getInstance().getDaoPrendas().lista());
        return "prendas";
    }

    @GetMapping("/nuevaPrenda")
    String nuevaPrenda(Model model){

        return "nuevaPrenda";
    }

    @PostMapping("/crearPrenda")
    String crearPrenda(String marca, TipoPrenda tipoPrenda, Model model){
        Prenda p = new Prenda(marca, tipoPrenda);
        DAOFactory.getInstance().getDaoPrendas().inserta(p);
        model.addAttribute("prendas",DAOFactory.getInstance().getDaoPrendas().lista());
        return "prendas";
    }

}
