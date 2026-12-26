package org.example.quoraappclone.Controllers;

import org.example.quoraappclone.Models.Question;
import org.example.quoraappclone.Models.User;
import org.example.quoraappclone.dtos.QuestionResponseDTO;
import org.example.quoraappclone.dtos.UserDTO;
import org.example.quoraappclone.dtos.UserResponseDTO;
import org.example.quoraappclone.services.UserFeedService;
import org.example.quoraappclone.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private UserService userService;

    private UserFeedService userFeedService;

    public UserController(UserService userService, UserFeedService userFeedService){
        this.userService= userService;
        this.userFeedService= userFeedService;
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers(){
        return userService.getAllUsers().stream().map(UserResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id){
        Optional<User> user = userService.getUserById(id);
        return user.map(UserResponseDTO::from).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public UserResponseDTO createUser(@RequestBody UserDTO userDTO){
        return UserResponseDTO.from(userService.createUser(userDTO));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{userId}/followTag/{tagId}")
    public ResponseEntity<Void> followTag(@PathVariable Long userId, @PathVariable Long tagId){
        userService.followTag(userId,tagId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}/feed")
    public ResponseEntity<List<QuestionResponseDTO>> getuserFeed(@PathVariable Long userId, @RequestParam int page, @RequestParam int size){
        List<Question> questions = userFeedService.getUserFeed(userId, page, size);
        return ResponseEntity.ok(questions.stream().map(QuestionResponseDTO::from).toList());


    }


}
