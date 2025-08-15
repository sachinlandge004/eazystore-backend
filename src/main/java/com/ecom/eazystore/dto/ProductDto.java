package com.ecom.eazystore.dto;

import jakarta.persistence.Column;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class ProductDto {

    private Long productId;

    private String name;

    private String description;

    private BigDecimal price;

    private Integer popularity;

    private String imageUrl;

    private Instant createdAt;

}
