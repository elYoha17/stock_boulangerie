
package com.programming.stock_boulangerie.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@lombok.Setter
@lombok.Getter
@lombok.AllArgsConstructor
@Entity
@Table (name = "TypePoduit")
public class TypeProduit {
    
    @Id
    @Column(name = "IdType", length = 20, nullable = false )
    private String IdType ; 
    @Column(name ="LibelleTypePRO", length = 200, nullable = false)
    private String LibelleTypePro;
    @Column(name = "CreateAt")
    private LocalDateTime createdAt;
    public TypeProduit(){     
    }
    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
    }

