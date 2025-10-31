package com.cpifppiramide.prueba1.controllers;

import com.cpifppiramide.prueba1.dao.DAOFactory;
import com.cpifppiramide.prueba1.entidades.Color;
import com.cpifppiramide.prueba1.entidades.Ejemplar;
import com.cpifppiramide.prueba1.entidades.Prenda;
import com.cpifppiramide.prueba1.entidades.Talla;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EjemplaresController {

    @RequestMapping("/ejemplares/nuevo")
    String newEjemplar(){
        return"nuevoejemplar";
    }

    @PostMapping("/nuevoEjemplar")
    String ejemplar(int stock, String prenda, Color color, Talla talla, Model model){
       Prenda p = DAOFactory.getInstance().getDaoPrendas().ver(prenda);
        Ejemplar ejemplar = new Ejemplar(p,color,talla,stock);
        DAOFactory.getInstance().getDaoEjemplares().inserta(ejemplar);
        model.addAttribute("prendas",DAOFactory.getInstance().getDaoPrendas().lista());
        return "prendas";
    }

}
