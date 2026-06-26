package com.example.usermanager.users;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class CreateUsersRequest {

    @Valid
    public List<UserItem> users;

    public static class UserItem {
        @NotBlank
        public String firstName;

        @NotBlank
        public String lastName;

        @NotBlank
        public String phoneNumber;
    }
}
