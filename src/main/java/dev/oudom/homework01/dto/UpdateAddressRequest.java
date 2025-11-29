package dev.oudom.homework01.dto;

public record UpdateAddressRequest(
        String street,
        String suit,
        String city,
        String zipcode,
        UpdateGeoRequest geo
) {
}
