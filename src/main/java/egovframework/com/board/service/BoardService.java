package egovframework.com.board.service;

import java.util.List;

import egovframework.com.board.vo.BoardVO;

public interface BoardService {
    List<BoardVO> selectBoardList();
    BoardVO selectBoard(long id);
    void insertBoard(BoardVO board);
    void updateBoard(BoardVO board);
    void deleteBoard(long id);
}
