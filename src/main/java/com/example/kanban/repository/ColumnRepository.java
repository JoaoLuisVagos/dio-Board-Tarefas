package com.example.kanban.repository;

import com.example.kanban.domain.ColumnEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ColumnRepository extends JpaRepository<ColumnEntity, Long> {
    List<ColumnEntity> findByBoardIdOrderByPosition(Long boardId);
    ColumnEntity findByBoardIdAndType(Long boardId, com.example.kanban.domain.ColumnType type);
}
