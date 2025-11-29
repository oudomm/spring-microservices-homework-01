package dev.oudom.homework01.dto;

public record AddressResponse(
        String street,
        String suit,
        String city,
        String zipcode,
        GeoResponse geo
) {
}
