package org.example.quoraappclone.Controllers;

import org.example.quoraappclone.Models.Tag;
import org.example.quoraappclone.dtos.TagDTO;
import org.example.quoraappclone.dtos.TagResponseDTO;
import org.example.quoraappclone.services.TagService;
import org.example.quoraappclone.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/tags")
public class TagController {


    public TagService tagService;
    public TagController(TagService tagService, UserService userService){
        this.tagService = tagService;
    }

    @GetMapping
    public List<TagResponseDTO> getAllTags(){
        return tagService.getAllTags().stream().map(TagResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TagResponseDTO> getTagById(@PathVariable Long id){
       Optional<Tag> tag=  tagService.getTagById(id);
       return tag.map(TagResponseDTO::from).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public TagResponseDTO createTag(@RequestBody TagDTO tagDTO){
        return TagResponseDTO.from(tagService.createTag(tagDTO));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTagById(@PathVariable Long id){
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}

