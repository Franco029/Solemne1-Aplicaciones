package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.RemedioEntity;
import com.example.demo.interfaces.IRemedioService;

@Controller
@RequestMapping("/crud/remedio") 
public class RemedioController {

    @Autowired
    private IRemedioService service;

    @GetMapping({"", "/"})
    public String remedio(Model model) {
        List<RemedioEntity> remedios = service.findAll();
        model.addAttribute("remedios", remedios); 
        return "indexremedio";
    }

    // 2. CREATE
    @GetMapping("/formulario")
    public String mostrarFormularioCrear(Model model) {
        model.addAttribute("remedio", new RemedioEntity());
        return "remedio-form";
    }

    // 3. UPDATE
    @GetMapping("/formulario/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        RemedioEntity remedio = service.findById(id);
        model.addAttribute("remedio", remedio);
        return "remedio-form";
    }

    // 4. CREATE / UPDATE
    @PostMapping("/save")
    public String guardarRemedio(@ModelAttribute("remedio") RemedioEntity remedio) {        
        service.save(remedio);
        return "redirect:/crud/remedio"; 
    }

    // 5. DELETE
    @GetMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/crud/remedio";
    }
}