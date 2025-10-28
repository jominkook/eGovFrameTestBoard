package egovframework.com.board.service;

import java.util.List;

import javax.annotation.Resource;

import javax.annotation.Resource;
import org.springframework.stereotype.Service;

import egovframework.com.board.dao.BoardDAO;
import egovframework.com.board.vo.BoardVO;

@Service
public class BoardServiceImpl implements BoardService {

    @Resource(name = "boardDAO")
    private BoardDAO boardDAO;

    public List<BoardVO> selectBoardList() {
        try {
            return boardDAO.selectBoardList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public BoardVO selectBoard(long id) {
        try {
            return boardDAO.selectBoard(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void insertBoard(BoardVO board) {
        try {
            boardDAO.insertBoard(board);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updateBoard(BoardVO board) {
        try {
            boardDAO.updateBoard(board);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteBoard(long id) {
        try {
            boardDAO.deleteBoard(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
