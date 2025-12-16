package dev.oudom.homework01.dto;

public record UpdateUserRequest(
        String name,
        Integer age,
        String email,
        String phoneNumber,
        String website,
        UpdateAddressRequest address,
        UpdateCompanyRequest company
) {
}
