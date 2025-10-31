package com.cpifppiramide.prueba1.controllers;

import com.cpifppiramide.prueba1.dao.DAOFactory;
import com.cpifppiramide.prueba1.entidades.Ejemplar;
import com.cpifppiramide.prueba1.entidades.Prenda;
import com.cpifppiramide.prueba1.entidades.TipoPrenda;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PrendasRestController {

    @GetMapping("/api/prendas")
    List<Prenda> getprendas() {

        List<Prenda> listaPrendas = DAOFactory.getInstance().getDaoPrendas().lista();

        return listaPrendas;
    }

    @GetMapping("/api/prendas/{marca}")
    Prenda verPrenda(@PathVariable String marca) {
        Prenda prenda = DAOFactory.getInstance().getDaoPrendas().ver(marca);
        List<Ejemplar> listEjemplares = DAOFactory.getInstance().getDaoEjemplares().get(prenda);
        prenda.setEjemplares(listEjemplares);

        return prenda;
    }

    @PostMapping("/api/prendas/insertar")
    Prenda insertaPrendas(@RequestBody Prenda p){

        DAOFactory.getInstance().getDaoPrendas().inserta(p);

        return p;
    }
}
