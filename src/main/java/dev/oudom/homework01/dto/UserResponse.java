package dev.oudom.homework01.dto;

public record UserResponse(
        String id,
        String name,
        String username,
        String email,
        String phoneNumber,
        String website,
        AddressResponse address,
        CompanyResponse company
) {
}
