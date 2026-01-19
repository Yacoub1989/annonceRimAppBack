package com.example.annonce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.annonce.dto.Ad;

public interface AdRepository extends JpaRepository<Ad, Long> {
}
