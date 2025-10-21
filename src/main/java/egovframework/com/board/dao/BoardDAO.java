package egovframework.com.board.dao;
import java.util.List;


import org.springframework.stereotype.Repository;

import egovframework.com.board.vo.BoardVO;
import egovframework.rte.psl.dataaccess.EgovAbstractDAO;

@Repository("boardDAO")
public class BoardDAO extends EgovAbstractDAO {

    // MyBatis SqlSession 주입을 위한 필드와 setter 추가
    private org.apache.ibatis.session.SqlSession sqlSession;

    public void setSqlSession(org.apache.ibatis.session.SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    public List<BoardVO> selectBoardList() throws Exception {
        return (List<BoardVO>) list("BoardDAO.selectBoardList");
    }

    public BoardVO selectBoard(Long id) throws Exception {
        return (BoardVO) select("BoardDAO.selectBoard", id);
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