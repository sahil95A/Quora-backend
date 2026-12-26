package org.example.quoraappclone.services;

import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.example.quoraappclone.Models.Answer;
import org.example.quoraappclone.Models.Question;
import org.example.quoraappclone.Models.User;
import org.example.quoraappclone.dtos.AnswerDTO;
import org.example.quoraappclone.repositories.AnswerRepository;
import org.example.quoraappclone.repositories.QuestionRepository;
import org.example.quoraappclone.repositories.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;

    public AnswerService(AnswerRepository answerRepository,QuestionRepository questionRepository,UserRepository userRepository){
        this.answerRepository= answerRepository;
        this.questionRepository=questionRepository;
        this.userRepository=userRepository;
    }

    public List<Answer> getAnswersByQuestionId(Long questionId, int page, int size){
        return answerRepository.findByQuestionId(questionId, PageRequest.of(page, size)).getContent();
    }

    public Optional<Answer> getAnswerById(Long id){
        return answerRepository.findById(id);
    }

    public Answer createAnswer(AnswerDTO answerDTO){
        Answer answer= new Answer();
        answer.setContent(answerDTO.getContent());
        Optional<User> user = userRepository.findById(answerDTO.getUserId()); //finds the user related to the given id
        user.ifPresent(answer::setUser);

        Optional<Question> question = questionRepository.findById(answerDTO.getQuestionId()); //finds the question related to the given id
        question.ifPresent(answer::setQuestion);
        return answerRepository.save(answer);
    }

    public void deleteAnswer(Long id){
        answerRepository.deleteById(id);
    }

}
