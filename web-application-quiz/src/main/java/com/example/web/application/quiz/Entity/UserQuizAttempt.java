package com.example.web.application.quiz.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user_quiz_attempt")
public class UserQuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One user can attempt many quizzes
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserData user;

    // One quiz can be attempted many times by different users
    @ManyToOne
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    private int score;                 // Score obtained in quiz
    private int totalQuestions;        // Total questions in quiz
    private int correctAnswers;        // Total correct answers
    private LocalDateTime attemptTime; // Time of attempt
}
