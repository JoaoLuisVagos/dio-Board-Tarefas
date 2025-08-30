package com.example.kanban.controller;

import com.example.kanban.domain.Board;
import com.example.kanban.service.BoardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
public class BoardController {
    private final BoardService boardService;
    public BoardController(BoardService s){ this.boardService = s; }

    @PostMapping
    public ResponseEntity<Board> create(@RequestParam String name){
        Board b = boardService.createBoard(name);
        return ResponseEntity.ok(b);
    }

    @GetMapping
    public ResponseEntity<List<Board>> list(){ return ResponseEntity.ok(boardService.listAll()); }

    @DeleteMapping
    public ResponseEntity<Void> deleteAll(){ boardService.deleteAll(); return ResponseEntity.noContent().build(); }
}
