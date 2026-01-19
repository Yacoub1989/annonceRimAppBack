package com.example.annonce.controller;


import com.example.annonce.dto.*;
import com.example.annonce.dto.AdCreateRequest;
import com.example.annonce.dto.AdResponse;
import com.example.annonce.dto.AdUpdateRequest;
import com.example.annonce.service.AdService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ads")
public class AdController {

    @Autowired
    private  AdService service;


    @GetMapping
    public List<AdResponse> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public AdResponse get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdResponse create(@Valid @RequestBody AdCreateRequest req) {
        return service.create(req);
    }

    @PutMapping("/{id}")
    public AdResponse update(@PathVariable Long id, @Valid @RequestBody AdUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
