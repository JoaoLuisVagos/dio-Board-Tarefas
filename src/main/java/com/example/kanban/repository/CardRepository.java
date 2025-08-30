package com.example.kanban.repository;

import com.example.kanban.domain.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByColumnBoardId(Long boardId);
}
