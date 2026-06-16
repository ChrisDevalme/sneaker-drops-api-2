package com.pluralsight.sneakerdrops.controller;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sneakers") // Writes an endpoint for all mapping
@CrossOrigin // Allows the front-end to communicate
public class SneakerController {

    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAll(@RequestParam(required = false) Integer year,
                                @RequestParam(required = false) String brand,
                                @RequestParam(required = false) Double price,
                                @RequestParam(required = false) String model,
                                @RequestParam(required = false) String sort) {
        return sneakerService.search (year, brand, price, model, sort);
    }


    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable long id) {
        return sneakerService.byId(id);
    }


}