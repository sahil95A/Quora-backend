package org.example.quoraappclone;

import org.example.quoraappclone.Models.Question;
import org.example.quoraappclone.Models.Tag;
import org.example.quoraappclone.Models.User;
import org.example.quoraappclone.repositories.QuestionRepository;
import org.example.quoraappclone.repositories.TagRepository;
import org.example.quoraappclone.repositories.UserRepository;
import org.example.quoraappclone.services.UserFeedService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Needs MySQL. @Transactional removes the test data after each test.
@SpringBootTest
@Transactional
class UserFeedTest {

    @Autowired
    private UserFeedService userFeedService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TagRepository tagRepository;
    @Autowired
    private QuestionRepository questionRepository;

    @Test
    void questionWithTwoFollowedTagsShowsOnlyOnce() {
        Tag java = saveTag("java");
        Tag spring = saveTag("spring");
        Question first = saveQuestion("first", Set.of(java, spring));
        Question second = saveQuestion("second", Set.of(java, spring));
        Question third = saveQuestion("third", Set.of(java, spring));
        User user = new User();
        user.setUsername("asha");
        user.setFollowedTags(Set.of(java, spring));
        userRepository.save(user);

        assertEquals(List.of(third.getId(), second.getId()), feedPage(user, 0));
        assertEquals(List.of(first.getId()), feedPage(user, 1));
    }

    private List<Long> feedPage(User user, int page) {
        return userFeedService.getUserFeed(user.getId(), page, 2).stream().map(Question::getId).toList();
    }

    private Tag saveTag(String name) {
        Tag tag = new Tag();
        tag.setName(name);
        return tagRepository.save(tag);
    }

    private Question saveQuestion(String title, Set<Tag> tags) {
        Question question = new Question();
        question.setTitle(title);
        question.setTags(tags);
        return questionRepository.save(question);
    }
}
