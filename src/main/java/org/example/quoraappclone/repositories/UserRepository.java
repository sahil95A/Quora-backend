package org.example.quoraappclone.repositories;

import org.example.quoraappclone.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Long id(Long id);

    void deleteUserById(Long id);
}
