package org.example.quoraappclone.dtos;

import lombok.Data;
import org.example.quoraappclone.Models.Answer;

@Data
public class AnswerResponseDTO {
    private Long id;
    private String content;
    private Long questionId;
    private UserResponseDTO user;

    public static AnswerResponseDTO from(Answer answer) {
        AnswerResponseDTO dto = new AnswerResponseDTO();
        dto.setId(answer.getId());
        dto.setContent(answer.getContent());
        if (answer.getQuestion() != null) {
            dto.setQuestionId(answer.getQuestion().getId());
        }
        if (answer.getUser() != null) {
            dto.setUser(UserResponseDTO.from(answer.getUser()));
        }
        return dto;
    }
}
