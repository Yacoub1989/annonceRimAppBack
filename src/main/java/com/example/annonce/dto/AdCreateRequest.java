package com.example.annonce.dto;

import autovalue.shaded.org.jetbrains.annotations.NotNull;
import jakarta.validation.constraints.*;

public class AdCreateRequest {

    @NotBlank
    @Size(max = 120)
    private String title;

    @NotBlank
    @Size(max = 4000)
    private String description;

    @NotNull
    @Min(1)
    private Integer price;

    @NotBlank
    @Size(max = 60)
    private String city;

    @NotBlank
    @Size(max = 60)
    private String category;

    @NotBlank
    @Size(max = 30)
    private String phone;

    public AdCreateRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
