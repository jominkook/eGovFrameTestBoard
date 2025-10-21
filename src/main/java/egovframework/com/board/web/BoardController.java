package egovframework.com.board.web;

import egovframework.com.board.service.BoardService;
import egovframework.com.board.vo.BoardVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/board")
public class BoardController {
    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(BoardController.class);

    @Autowired
    private BoardService boardService;

    @RequestMapping(value = "/list.do", method = RequestMethod.GET)
    public String list(Model model) {
        List<BoardVO> boardList = boardService.selectBoardList();
        model.addAttribute("boardList", boardList);
        logger.info("게시판 목록 조회: {}건", boardList.size());
        return "egovframework/board/list";
    }

    @RequestMapping(value = "/view/{id}.do", method = RequestMethod.GET)
    public String view(@PathVariable("id") long id, Model model) {
        BoardVO board = boardService.selectBoard(id);
        model.addAttribute("board", board);
        return "egovframework/board/view";
    }

    @RequestMapping(value = "/write.do", method = RequestMethod.GET)
    public String writeForm() {
        return "egovframework/board/write";
    }

    @RequestMapping(value = "/write.do", method = RequestMethod.POST)
    public String write(@ModelAttribute BoardVO board, Model model) {
        boardService.insertBoard(board);
        logger.info("게시글 등록: {}", board.getTitle());
        model.addAttribute("message", org.springframework.context.i18n.LocaleContextHolder.getLocale() != null ?
            org.springframework.context.support.MessageSourceAccessor.class.cast(
                org.springframework.web.context.ContextLoader.getCurrentWebApplicationContext().getBean("messageSourceAccessor")
            ).getMessage("board.success.insert") : "글이 성공적으로 등록되었습니다.");
        return "redirect:/board/list.do";
    }

    @RequestMapping(value = "/edit/{id}.do", method = RequestMethod.GET)
    public String editForm(@PathVariable("id") long id, Model model) {
        BoardVO board = boardService.selectBoard(id);
        model.addAttribute("board", board);
        return "egovframework/board/edit";
    }

    @RequestMapping(value = "/edit.do", method = RequestMethod.POST)
    public String edit(@ModelAttribute BoardVO board, Model model) {
        boardService.updateBoard(board);
        logger.info("게시글 수정: {}", board.getId());
        model.addAttribute("message", org.springframework.context.i18n.LocaleContextHolder.getLocale() != null ?
            org.springframework.context.support.MessageSourceAccessor.class.cast(
                org.springframework.web.context.ContextLoader.getCurrentWebApplicationContext().getBean("messageSourceAccessor")
            ).getMessage("board.success.update") : "글이 성공적으로 수정되었습니다.");
        return "redirect:/board/list.do";
    }

    @RequestMapping(value = "/delete/{id}.do", method = RequestMethod.POST)
    public String delete(@PathVariable("id") long id, Model model) {
        boardService.deleteBoard(id);
        logger.info("게시글 삭제: {}", id);
        model.addAttribute("message", org.springframework.context.i18n.LocaleContextHolder.getLocale() != null ?
            org.springframework.context.support.MessageSourceAccessor.class.cast(
                org.springframework.web.context.ContextLoader.getCurrentWebApplicationContext().getBean("messageSourceAccessor")
            ).getMessage("board.success.delete") : "글이 성공적으로 삭제되었습니다.");
        return "redirect:/board/list.do";
    }
}
