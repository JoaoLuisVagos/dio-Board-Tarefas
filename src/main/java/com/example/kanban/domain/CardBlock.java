package com.example.kanban.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "card_blocks")
public class CardBlock {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id")
    private Card card;
    private String action; // BLOCK/UNBLOCK
    @Column(columnDefinition = "TEXT")
    private String reason;
    private LocalDateTime at = LocalDateTime.now();

    public CardBlock(){}
    public CardBlock(Card card, String action, String reason){ this.card = card; this.action = action; this.reason = reason; }
    public Long getId(){ return id; }
    public Card getCard(){ return card; }
    public String getAction(){ return action; }
    public String getReason(){ return reason; }
    public LocalDateTime getAt(){ return at; }
}
