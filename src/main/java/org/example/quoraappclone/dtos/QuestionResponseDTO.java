package org.example.quoraappclone.dtos;

import lombok.Data;
import org.example.quoraappclone.Models.Question;

import java.util.List;

@Data
public class QuestionResponseDTO {
    private Long id;
    private String title;
    private String content;
    private UserResponseDTO user;
    private List<TagResponseDTO> tags;

    public static QuestionResponseDTO from(Question question) {
        QuestionResponseDTO dto = new QuestionResponseDTO();
        dto.setId(question.getId());
        dto.setTitle(question.getTitle());
        dto.setContent(question.getContent());
        if (question.getUser() != null) {
            dto.setUser(UserResponseDTO.from(question.getUser()));
        }
        dto.setTags(question.getTags().stream().map(TagResponseDTO::from).toList());
        return dto;
    }
}
