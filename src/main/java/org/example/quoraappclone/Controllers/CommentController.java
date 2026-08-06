package org.example.quoraappclone.Controllers;

import org.example.quoraappclone.Models.Answer;
import org.example.quoraappclone.Models.Comment;
import org.example.quoraappclone.dtos.CommentDTO;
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
    public List<Comment> getCommentsByAnswerId(@PathVariable Long answerId,
                                               @RequestParam int page,
                                               @RequestParam int size){
        return commentService.getCommentsByAnswerId(answerId, page, size);
    }
    @GetMapping("/comment/ {commentId}")
    public List<Comment> getRepliesByCommentId(@PathVariable Long commentId,
                                               @RequestParam int page,
                                               @RequestParam int size){
        return commentService.getRepliesByComementId(commentId, page, size);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id){
        Optional<Comment> comment = commentService.getCommentById(id);
        return comment.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Comment createComment(@RequestBody CommentDTO commentDTO){
        return commentService.createComment(commentDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommentById(@PathVariable Long id){
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

}
