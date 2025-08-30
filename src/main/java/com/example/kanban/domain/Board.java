package com.example.kanban.domain;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "boards")
public class Board {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<ColumnEntity> columns = new ArrayList<>();

    public Board() {}
    public Board(String name){ this.name = name; }

    public Long getId(){ return id; }
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }
    public List<ColumnEntity> getColumns(){ return columns; }
}
