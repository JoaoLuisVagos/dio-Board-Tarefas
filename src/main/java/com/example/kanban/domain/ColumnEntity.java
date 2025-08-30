package com.example.kanban.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "columns")
public class ColumnEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int position;
    @Enumerated(EnumType.STRING)
    private ColumnType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "board_id")
    private Board board;

    public ColumnEntity(){}
    public ColumnEntity(String name, int position, ColumnType type){ this.name=name; this.position=position; this.type=type; }

    public Long getId(){ return id; }
    public String getName(){ return name; }
    public int getPosition(){ return position; }
    public ColumnType getType(){ return type; }
    public void setBoard(Board b){ this.board = b; }
}
