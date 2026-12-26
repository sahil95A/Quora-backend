package org.example.quoraappclone.services;

import org.example.quoraappclone.Models.Tag;
import org.example.quoraappclone.dtos.TagDTO;
import org.example.quoraappclone.repositories.QuestionRepository;
import org.example.quoraappclone.repositories.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class TagService {

    private final TagRepository tagRepository;
    private final QuestionRepository questionRepository;
    public TagService(TagRepository tagRepository, QuestionRepository questionRepository){
        this.tagRepository= tagRepository;
        this.questionRepository= questionRepository;
    }

    public List<Tag> getAllTags(){
       return  tagRepository.findAll();
    }

    public Optional<Tag> getTagById(Long id){
        return tagRepository.findById(id);
    }

    public Tag createTag(TagDTO tagDTO){
        Tag tag = new Tag();
        tag.setName(tagDTO .getName());
        return tagRepository.save(tag);
    }

    // The rows that link this tag to questions and users must go first,
    // or MySQL refuses to delete the tag.
    @Transactional
    public void deleteTag(Long id){
        tagRepository.removeTagFromQuestions(id);
        tagRepository.removeTagFromUsers(id);
        tagRepository.deleteById(id);
    }


}
