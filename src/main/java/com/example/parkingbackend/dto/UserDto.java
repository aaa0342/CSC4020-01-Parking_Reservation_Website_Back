package com.example.parkingbackend.dto;

import com.example.parkingbackend.domain.User;

public class UserDto {

    private Long userId;
    private String name;
    private String email;
    private String phone;

    public static UserDto from(User user) {
        UserDto dto = new UserDto();
        dto.userId = user.getUserId();
        dto.name = user.getName();
        dto.email = user.getEmail();
        dto.phone = user.getPhone();
        return dto;
    }

    public Long getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
