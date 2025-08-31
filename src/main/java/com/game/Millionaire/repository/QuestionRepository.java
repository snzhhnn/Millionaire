package com.game.Millionaire.repository;

import com.game.Millionaire.model.Question;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface QuestionRepository extends JpaRepository<Question, UUID> {
    void deleteById(@NonNull UUID id);
    @Query(value = "SELECT * FROM question WHERE :level = any(levels);", nativeQuery = true)
    List<Question> getAllByLevel(@NonNull @Param("level") Integer level);
    @Query(value = "SELECT * FROM get_random_questions()", nativeQuery = true)
    List<Question> getQuestionsForGame();
    @Query(value = "SELECT * FROM change_question_by_level( :level, :used_questions)", nativeQuery = true)
    Question changeQuestionByLevel(@NonNull @Param("level") Integer level, @NonNull @Param("used_questions") UUID[] usedQuestions);
}