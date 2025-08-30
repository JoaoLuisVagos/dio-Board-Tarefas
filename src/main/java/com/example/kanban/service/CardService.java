package com.example.kanban.service;

import com.example.kanban.domain.*;
import com.example.kanban.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CardService {
    private final CardRepository cardRepo;
    private final ColumnRepository columnRepo;
    private final CardDurationRepository durationRepo;
    private final CardBlockRepository blockRepo;

    public CardService(CardRepository cardRepo, ColumnRepository columnRepo, CardDurationRepository durationRepo, CardBlockRepository blockRepo){
        this.cardRepo = cardRepo; this.columnRepo = columnRepo; this.durationRepo = durationRepo; this.blockRepo = blockRepo;
    }

    @Transactional
    public Card create(Long boardId, String title, String desc){
        ColumnEntity initial = columnRepo.findByBoardIdAndType(boardId, ColumnType.INITIAL);
        Card c = new Card(title, desc);
        c.setColumn(initial);
        cardRepo.save(c);
        CardDuration d = new CardDuration(c, initial);
        durationRepo.save(d);
        return c;
    }

    @Transactional
    public Card moveToNext(Long cardId){
        Card c = cardRepo.findById(cardId).orElseThrow();
        if (c.isBlocked()) throw new IllegalStateException("Card bloqueado");
        ColumnEntity current = c.getColumn();
        // find next by position
        List<ColumnEntity> cols = columnRepo.findByBoardIdOrderByPosition(current.getBoard().getId());
        int idx = -1;
        for (int i=0;i<cols.size();i++) if (cols.get(i).getId().equals(current.getId())) idx=i;
        if (idx==-1 || idx==cols.size()-1) throw new IllegalStateException("Não existe próxima coluna");
        ColumnEntity next = cols.get(idx+1);
        // leave duration
        List<CardDuration> open = durationRepo.findByCardIdOrderByEnteredAt(c.getId());
        for (CardDuration cd: open) if (cd.getLeftAt()==null) { cd.setLeftAt(LocalDateTime.now()); durationRepo.save(cd); break; }
        c.setColumn(next);
        cardRepo.save(c);
        CardDuration d = new CardDuration(c, next);
        durationRepo.save(d);
        return c;
    }

    @Transactional
    public Card cancel(Long cardId){
        Card c = cardRepo.findById(cardId).orElseThrow();
        ColumnEntity cancel = columnRepo.findByBoardIdAndType(c.getColumn().getBoard().getId(), ColumnType.CANCEL);
        // close durations
        List<CardDuration> open = durationRepo.findByCardIdOrderByEnteredAt(c.getId());
        for (CardDuration cd: open) if (cd.getLeftAt()==null) { cd.setLeftAt(LocalDateTime.now()); durationRepo.save(cd); break; }
        c.setColumn(cancel); cardRepo.save(c);
        CardDuration d = new CardDuration(c, cancel); durationRepo.save(d);
        return c;
    }

    @Transactional
    public Card block(Long cardId, String reason){
        Card c = cardRepo.findById(cardId).orElseThrow();
        c.setBlocked(true); cardRepo.save(c);
        CardBlock b = new CardBlock(c, "BLOCK", reason); blockRepo.save(b);
        return c;
    }

    @Transactional
    public Card unblock(Long cardId, String reason){
        Card c = cardRepo.findById(cardId).orElseThrow();
        c.setBlocked(false); cardRepo.save(c);
        CardBlock b = new CardBlock(c, "UNBLOCK", reason); blockRepo.save(b);
        return c;
    }

    public List<Card> listByBoard(Long boardId){ return cardRepo.findByColumnBoardId(boardId); }
}
