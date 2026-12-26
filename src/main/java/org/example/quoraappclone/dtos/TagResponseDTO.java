package org.example.quoraappclone.dtos;

import lombok.Data;
import org.example.quoraappclone.Models.Tag;

@Data
public class TagResponseDTO {
    private Long id;
    private String name;

    public static TagResponseDTO from(Tag tag) {
        TagResponseDTO dto = new TagResponseDTO();
        dto.setId(tag.getId());
        dto.setName(tag.getName());
        return dto;
    }
}
