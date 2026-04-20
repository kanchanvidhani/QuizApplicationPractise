package microservices.Quiz.service;

import microservices.Quiz.entities.Quiz;

import java.util.List;

public interface QuizService {

    Quiz add(Quiz quiz);
    List<Quiz> getAllQuiz();
    Quiz get(Long id);

}
