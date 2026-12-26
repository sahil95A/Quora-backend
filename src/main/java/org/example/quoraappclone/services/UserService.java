package org.example.quoraappclone.services;

import org.example.quoraappclone.Models.Tag;
import org.example.quoraappclone.Models.User;
import org.example.quoraappclone.dtos.UserDTO;
import org.example.quoraappclone.repositories.TagRepository;
import org.example.quoraappclone.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, TagRepository tagRepository, PasswordEncoder passwordEncoder){
        this.userRepository= userRepository;
        this.tagRepository= tagRepository;
        this.passwordEncoder= passwordEncoder;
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

    public void deleteUser(Long id){
        userRepository.deleteUserById(id);
    }

    public void followTag(Long userId, Long tagId){
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));
        Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("User Not Found"));
        user.getFollowedTags().add(tag);
        userRepository.save(user);

    }
}
