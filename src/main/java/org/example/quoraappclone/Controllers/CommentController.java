package org.example.quoraappclone.Controllers;

import org.example.quoraappclone.Models.Answer;
import org.example.quoraappclone.Models.Comment;
import org.example.quoraappclone.dtos.CommentDTO;
import org.example.quoraappclone.dtos.CommentResponseDTO;
import org.example.quoraappclone.services.AnswerService;
import org.example.quoraappclone.services.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/comments")
public class CommentController {

    private CommentService commentService;
    private AnswerService answerService;

    public CommentController(CommentService commentService, AnswerService answerService){
        this.commentService = commentService;
        this.answerService = answerService;
    }

    @GetMapping("/answer/{answerId}")
    public List<CommentResponseDTO> getCommentsByAnswerId(@PathVariable Long answerId,
                                               @RequestParam int page,
                                               @RequestParam int size){
        return commentService.getCommentsByAnswerId(answerId, page, size).stream().map(CommentResponseDTO::from).toList();
    }
    @GetMapping("/comment/ {commentId}")
    public List<CommentResponseDTO> getRepliesByCommentId(@PathVariable Long commentId,
                                               @RequestParam int page,
                                               @RequestParam int size){
        return commentService.getRepliesByComementId(commentId, page, size).stream().map(CommentResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentResponseDTO> getCommentById(@PathVariable Long id){
        Optional<Comment> comment = commentService.getCommentById(id);
        return comment.map(CommentResponseDTO::from).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public CommentResponseDTO createComment(@RequestBody CommentDTO commentDTO){
        return CommentResponseDTO.from(commentService.createComment(commentDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommentById(@PathVariable Long id){
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

}
