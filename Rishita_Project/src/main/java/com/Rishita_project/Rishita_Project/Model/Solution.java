package com.Rishita_project.Rishita_Project.Model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "solution")
public class Solution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String regNo;

    @Lob
    @Column(name = "final_query", columnDefinition = "CLOB")
    private String finalQuery;

    private Instant createdAt;

    public Solution() {}

    public Solution(String regNo, String finalQuery) {
        this.regNo = regNo;
        this.finalQuery = finalQuery;
        this.createdAt = Instant.now();
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public String getFinalQuery() { return finalQuery; }
    public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
