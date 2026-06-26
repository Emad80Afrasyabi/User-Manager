package com.example.usermanager.users;

public record GetUsersResponse(Long id, String firstName, String lastName, String phoneNumber) {

    public static GetUsersResponse from(User user) {
        return new GetUsersResponse(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getPhoneNumber()
        );
    }
}
