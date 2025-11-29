package dev.oudom.homework01.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private String street;
    private String suit;
    private String city;
    private String zipcode;
    private Geo geo;
}
