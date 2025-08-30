package com.example.kanban.service;

import com.example.kanban.domain.*;
import com.example.kanban.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BoardService {
    private final BoardRepository boardRepo;
    private final ColumnRepository columnRepo;

    public BoardService(BoardRepository boardRepo, ColumnRepository columnRepo){
        this.boardRepo = boardRepo;
        this.columnRepo = columnRepo;
    }

    @Transactional
    public Board createBoard(String name){
        Board b = new Board(name);
        boardRepo.save(b);
        // default columns: INITIAL (pos1), PENDING (none here), FINAL (pos2), CANCEL (pos3)
        ColumnEntity initial = new ColumnEntity("Backlog",1,ColumnType.INITIAL);
        initial.setBoard(b);
        ColumnEntity finalCol = new ColumnEntity("Done",2,ColumnType.FINAL);
        finalCol.setBoard(b);
        ColumnEntity cancel = new ColumnEntity("Cancelled",3,ColumnType.CANCEL);
        cancel.setBoard(b);
        columnRepo.save(initial);
        columnRepo.save(finalCol);
        columnRepo.save(cancel);
        return b;
    }

    public List<Board> listAll(){ return boardRepo.findAll(); }

    public void deleteAll(){ boardRepo.deleteAll(); }
}
