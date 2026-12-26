package org.example.quoraappclone.repositories;

import org.example.quoraappclone.Models.Answer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    Page<Answer> findByQuestionId(Long questionId, PageRequest pageable);

    @Modifying
    @Query("UPDATE Answer a SET a.user = null WHERE a.user.id = :userId")
    void removeUserFromAnswers(Long userId);


}



