package org.example.quoraappclone.services;

import org.example.quoraappclone.Models.Answer;
import org.example.quoraappclone.Models.Comment;
import org.example.quoraappclone.Models.User;
import org.example.quoraappclone.dtos.CommentDTO;
import org.example.quoraappclone.repositories.AnswerRepository;
import org.example.quoraappclone.repositories.CommentRepository;
import org.example.quoraappclone.repositories.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class CommentService {


    private final CommentRepository commentRepository;


    private final AnswerRepository answerRepository;

    public CommentService(CommentRepository commentRepository, AnswerRepository answerRepository) {
        this.commentRepository = commentRepository;
        this.answerRepository= answerRepository;
    }

    public List<Comment> getCommentsByAnswerId(Long answerId, int page, int size){
        return commentRepository.findByAnswerId(answerId, PageRequest.of(page, size)).getContent();
    }

    public List<Comment> getRepliesByComementId(Long commentId, int page, int size){
        return commentRepository.findByParentCommentId(commentId, PageRequest.of(page, size)).getContent();
    }

    public Optional<Comment> getCommentById(Long id){
        return commentRepository.findById(id);
    }

    public Comment createComment(CommentDTO commentDTO){
        Comment comment = new Comment();
        comment.setContent(commentDTO.getContent());
        Optional<Answer> answer= answerRepository.findById(commentDTO.getAnswerId());
        answer.ifPresent(comment::setAnswer);
        if(commentDTO.getParentCommentId() != null){
            Optional<Comment> parentComment= commentRepository.findById(commentDTO.getParentCommentId());
            parentComment.ifPresent(comment::setParentComment);
        }
        return commentRepository.save(comment);
    }

    public void deleteComment(Long id){
        commentRepository.deleteById(id); // also deletes its replies (cascade in Comment)
    }

}