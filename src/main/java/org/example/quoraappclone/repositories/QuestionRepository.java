package org.example.quoraappclone.repositories;

import org.example.quoraappclone.Models.Answer;
import org.example.quoraappclone.Models.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    // DISTINCT: a question with two of the tags must come back only once.
    // ORDER BY: without a fixed order, a question could move from one page to another.
    @Query("SELECT DISTINCT q from Question q join q.tags t where t.id in :tagIds order by q.id desc")
    Page<Question> findQuestionsByTags(Set<Long> tagIds, Pageable pageable);

    Question findQuestionById(Long id);

    @Modifying
    @Query("UPDATE Question q SET q.user = null WHERE q.user.id = :userId")
    void removeUserFromQuestions(Long userId);
}
