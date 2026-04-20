package microservices.Quiz.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Question {
    private Long Id;
    private String name;
    private Long quizId;
}
