package com.example.kanban.controller;

import com.example.kanban.domain.Card;
import com.example.kanban.service.CardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {
    private final CardService cardService;
    public CardController(CardService s){ this.cardService = s; }

    @PostMapping
    public ResponseEntity<Card> create(@RequestParam Long boardId, @RequestParam String title, @RequestParam(required=false) String desc){
        Card c = cardService.create(boardId, title, desc==null?"":desc);
        return ResponseEntity.ok(c);
    }

    @PostMapping("/{id}/move")
    public ResponseEntity<Card> move(@PathVariable Long id){ return ResponseEntity.ok(cardService.moveToNext(id)); }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Card> cancel(@PathVariable Long id){ return ResponseEntity.ok(cardService.cancel(id)); }

    @PostMapping("/{id}/block")
    public ResponseEntity<Card> block(@PathVariable Long id, @RequestParam String reason){ return ResponseEntity.ok(cardService.block(id, reason)); }

    @PostMapping("/{id}/unblock")
    public ResponseEntity<Card> unblock(@PathVariable Long id, @RequestParam String reason){ return ResponseEntity.ok(cardService.unblock(id, reason)); }

    @GetMapping("/board/{boardId}")
    public ResponseEntity<List<Card>> byBoard(@PathVariable Long boardId){ return ResponseEntity.ok(cardService.listByBoard(boardId)); }
}
