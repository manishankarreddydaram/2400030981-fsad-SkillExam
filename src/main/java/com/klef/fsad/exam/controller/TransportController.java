package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController 
{
    @Autowired
    private TransportService transportService;

    @PostMapping("/add")
    public String addTransport(@RequestBody Transport transport)
    {
        return transportService.addTransport(transport);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id)
    {
        return transportService.deleteTransport(id);
    }
}