package org.example.quoraappclone.Controllers;

import org.example.quoraappclone.Models.Question;
import org.example.quoraappclone.dtos.QuestionDTO;
import org.example.quoraappclone.dtos.QuestionResponseDTO;
import org.example.quoraappclone.services.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/questions")
public class QuestionController {
    private QuestionService questionService;

    public QuestionController(QuestionService questionService){
        this.questionService = questionService;
    }

    @GetMapping
    public List<QuestionResponseDTO> getAllQuestions(@RequestParam int page,
                                          @RequestParam int size){
        return questionService.getAllQuestion(page, size).stream().map(QuestionResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionResponseDTO> getQuestionById(@PathVariable Long id){
        Optional<Question> question= questionService.getQuestionById(id);
        return question.map(QuestionResponseDTO::from).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public QuestionResponseDTO createQuestion(@RequestBody QuestionDTO questionDTO){
        return QuestionResponseDTO.from(questionService.createQuestion(questionDTO));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id){
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
}
