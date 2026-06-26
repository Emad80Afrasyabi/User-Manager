package com.example.usermanager.users;

import java.util.List;

public record CreateUsersResponse(List<GetUsersResponse> createdUsers) {
}
