package org.example.quoraappclone.services;

import org.example.quoraappclone.Models.Tag;
import org.example.quoraappclone.Models.User;
import org.example.quoraappclone.dtos.UserDTO;
import org.example.quoraappclone.repositories.AnswerRepository;
import org.example.quoraappclone.repositories.QuestionRepository;
import org.example.quoraappclone.repositories.TagRepository;
import org.example.quoraappclone.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final PasswordEncoder passwordEncoder;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    public UserService(UserRepository userRepository, TagRepository tagRepository, PasswordEncoder passwordEncoder,
                       QuestionRepository questionRepository, AnswerRepository answerRepository){
        this.userRepository= userRepository;
        this.tagRepository= tagRepository;
        this.passwordEncoder= passwordEncoder;
        this.questionRepository= questionRepository;
        this.answerRepository= answerRepository;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    public User createUser(UserDTO userDto){
        User user= new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return userRepository.save(user);
    }

    // Keep the user's questions and answers, but without an author,
    // so other people's answers and comments are not lost.
    @Transactional
    public void deleteUser(Long id){
        questionRepository.removeUserFromQuestions(id);
        answerRepository.removeUserFromAnswers(id);
        userRepository.deleteById(id);
    }

    public void followTag(Long userId, Long tagId){
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));
        Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("User Not Found"));
        user.getFollowedTags().add(tag);
        userRepository.save(user);

    }
}
