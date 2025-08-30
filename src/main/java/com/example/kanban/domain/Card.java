package com.example.kanban.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cards")
public class Card {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(columnDefinition = "TEXT")
    private String description;
    private LocalDateTime createdAt = LocalDateTime.now();
    private boolean blocked = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "column_id")
    private ColumnEntity column;

    public Card(){}
    public Card(String title, String desc){ this.title=title; this.description=desc; }

    public Long getId(){ return id; }
    public String getTitle(){ return title; }
    public String getDescription(){ return description; }
    public LocalDateTime getCreatedAt(){ return createdAt; }
    public boolean isBlocked(){ return blocked; }
    public void setBlocked(boolean b){ blocked = b; }
    public ColumnEntity getColumn(){ return column; }
    public void setColumn(ColumnEntity c){ column = c; }
}
