package com.example.flowershop.controller;

import com.example.flowershop.domain.Flower;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/flowers")
public class FlowerController {

    @GetMapping
    public List<Flower> getFlowers() {
        return List.of(
            new Flower(25.5, 5.1, "red", "A beautiful red rose."),
            new Flower(15.0, 3.4, "white", "A lovely white tulip.")
        );
    }
}