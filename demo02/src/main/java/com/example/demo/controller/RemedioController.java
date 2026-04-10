package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.RemedioEntity;
import com.example.demo.interfaces.IRemedioService;

@RestController
@RequestMapping("/api/v1/entities/remedio")
public class RemedioController {

    @Autowired
    private IRemedioService service;

    @GetMapping({"", "/"})
    public List<RemedioEntity> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public RemedioEntity getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping({"", "/"})
    public RemedioEntity create(@RequestBody RemedioEntity remedio) {
        return service.save(remedio);
    }

    public RemedioEntity update(@PathVariable Long id, @RequestBody RemedioEntity remedio) {
        remedio.setId(id);
        return service.save(remedio);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}