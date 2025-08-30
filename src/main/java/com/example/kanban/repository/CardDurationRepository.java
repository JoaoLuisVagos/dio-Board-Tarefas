package com.example.kanban.repository;

import com.example.kanban.domain.CardDuration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CardDurationRepository extends JpaRepository<CardDuration, Long> {
    List<CardDuration> findByCardIdOrderByEnteredAt(Long cardId);
}
