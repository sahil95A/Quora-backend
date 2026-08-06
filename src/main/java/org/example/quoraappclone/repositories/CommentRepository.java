package org.example.quoraappclone.repositories;

import org.example.quoraappclone.Models.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    Page<Comment> findByAnswerId(Long answerId, PageRequest pageable);
    Page<Comment> findByParentCommentId(Long parentCommentId, PageRequest pageable);

    Comment findCommentById(Long id);

    void deleteCommentById(Long id);
}
