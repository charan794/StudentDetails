package org.example.studentdetails.controller;

import org.example.studentdetails.entity.SEntity;
import org.example.studentdetails.service.SService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SController {

    @Autowired
    private SService service;

    @PostMapping("/add")
    public SEntity add(@RequestBody SEntity S) {
        return service.storeData(S);
    }
    @GetMapping("/FindAll")
    public List<SEntity> findAll(){
        return service.findAll();
    }

}