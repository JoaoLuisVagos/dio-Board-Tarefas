package com.example.kanban.repository;

import com.example.kanban.domain.CardBlock;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CardBlockRepository extends JpaRepository<CardBlock, Long> {
    List<CardBlock> findByCardIdOrderByAt(Long cardId);
}
