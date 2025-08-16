package com.govtschemes.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Scheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String startAge;

    private String endAge;

    private String caste;

    private String gender;

    private String maritalStatus;

    private String userType;

    private String title;

    @Column(length = 5000)
    private String description;

    private String documents;

    private String status;

    @OneToMany(cascade = CascadeType.REMOVE , fetch = FetchType.LAZY, mappedBy = "scheme")
    @JsonIgnore
    private List<Application> application;

    @OneToMany(cascade = CascadeType.REMOVE , fetch = FetchType.LAZY, mappedBy = "scheme")
    @JsonIgnore
    private List<Query> query;
}
