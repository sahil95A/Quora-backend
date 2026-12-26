package org.example.quoraappclone.dtos;

import lombok.Data;
import org.example.quoraappclone.Models.Comment;

@Data
public class CommentResponseDTO {
    private Long id;
    private String content;
    private Long answerId;
    private Long parentCommentId;

    public static CommentResponseDTO from(Comment comment) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        if (comment.getAnswer() != null) {
            dto.setAnswerId(comment.getAnswer().getId());
        }
        if (comment.getParentComment() != null) {
            dto.setParentCommentId(comment.getParentComment().getId());
        }
        return dto;
    }
}
