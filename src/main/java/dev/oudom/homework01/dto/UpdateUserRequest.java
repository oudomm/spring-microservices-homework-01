package dev.oudom.homework01.dto;

public record UpdateUserRequest(
        String name,
        String email,
        String phoneNumber,
        String website,
        UpdateAddressRequest address,
        UpdateCompanyRequest company
) {
}
