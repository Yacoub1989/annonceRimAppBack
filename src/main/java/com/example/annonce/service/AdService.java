package com.example.annonce.service;

import com.example.annonce.dto.*;
import com.example.annonce.repository.AdRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AdService {

    @Autowired
    private  AdRepository repo;


    public List<AdResponse> list() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }


    public AdResponse get(Long id) {
        Ad ad = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found: " + id));
        return toResponse(ad);
    }


    public AdResponse create(AdCreateRequest req) {
        Ad ad = new Ad();

        ad.setTitle(req.getTitle());
        ad.setDescription(req.getDescription());
        ad.setPrice(req.getPrice());
        ad.setCity(req.getCity());
        ad.setCategory(req.getCategory());
        ad.setPhone(req.getPhone());

        ad = repo.save(ad);
        return toResponse(ad);
    }


    public AdResponse update(Long id, AdUpdateRequest req) {
        Ad ad = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found: " + id));

        ad.setTitle(req.getTitle());
        ad.setDescription(req.getDescription());
        ad.setPrice(req.getPrice());
        ad.setCity(req.getCity());
        ad.setCategory(req.getCategory());
        ad.setPhone(req.getPhone());

        return toResponse(ad);
    }


    public void delete(Long id) {
        if (!repo.existsById(id)) throw new RuntimeException("Ad not found: " + id);
        repo.deleteById(id);
    }

    private AdResponse toResponse(Ad ad) {
        return new AdResponse(
                ad.getId(),
                ad.getTitle(),
                ad.getDescription(),
                ad.getPrice(),
                ad.getCity(),
                ad.getCategory(),
                ad.getPhone(),
                ad.getCreatedAt()
        );
    }
}

