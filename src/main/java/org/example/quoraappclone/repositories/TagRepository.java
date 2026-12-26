package org.example.quoraappclone.repositories;

import org.example.quoraappclone.Models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {
    Tag findTagById(Long id);

    @Modifying
    @Query(value = "DELETE FROM question_tags WHERE tag_id = :tagId", nativeQuery = true)
    void removeTagFromQuestions(Long tagId);

    @Modifying
    @Query(value = "DELETE FROM user_tags WHERE tag_id = :tagId", nativeQuery = true)
    void removeTagFromUsers(Long tagId);
}
