package org.example.quoraappclone.dtos;

import lombok.Data;
import org.example.quoraappclone.Models.User;

@Data
public class UserResponseDTO {
    private Long id;
    private String username;

    public static UserResponseDTO from(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        return dto;
    }
}
