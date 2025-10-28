package egovframework.com.board.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import egovframework.com.board.vo.BoardVO;
import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

@Repository("boardDAO")
public class BoardDAO extends EgovAbstractMapper {

    public List<BoardVO> selectBoardList() throws Exception {
        return selectList("BoardDAO.selectBoardList");
    }

    public BoardVO selectBoard(Long id) throws Exception {
        return selectOne("BoardDAO.selectBoard", id);
    }

    public void insertBoard(BoardVO board) throws Exception {
        insert("BoardDAO.insertBoard", board);
    }

    public void updateBoard(BoardVO board) throws Exception {
        update("BoardDAO.updateBoard", board);
    }

    public void deleteBoard(Long id) throws Exception {
        delete("BoardDAO.deleteBoard", id);
    }
}
