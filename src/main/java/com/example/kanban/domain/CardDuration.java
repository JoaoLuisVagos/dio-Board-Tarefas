package com.example.kanban.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "card_durations")
public class CardDuration {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id")
    private Card card;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "column_id")
    private ColumnEntity column;
    private LocalDateTime enteredAt = LocalDateTime.now();
    private LocalDateTime leftAt;

    public CardDuration(){}
    public CardDuration(Card card, ColumnEntity column){ this.card = card; this.column = column; }
    public void setLeftAt(LocalDateTime t){ this.leftAt = t; }
    public LocalDateTime getEnteredAt(){ return enteredAt; }
    public LocalDateTime getLeftAt(){ return leftAt; }
}
