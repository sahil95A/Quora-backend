package org.example.quoraappclone.Controllers;

import org.example.quoraappclone.Models.Tag;
import org.example.quoraappclone.dtos.TagDTO;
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
    public List<Tag> getAllTags(){
        return tagService.getAllTags();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tag> getTagById(@PathVariable Long id){
       Optional<Tag> tag=  tagService.getTagById(id);
       return tag.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Tag createTag(@RequestBody TagDTO tagDTO){
        return tagService.createTag(tagDTO);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTagById(@PathVariable Long id){
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}

