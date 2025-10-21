-- 게시판 테이블 생성
CREATE TABLE board (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    writer VARCHAR(100) NOT NULL,
    reg_date DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 샘플 데이터 삽입
INSERT INTO board (title, content, writer) VALUES
('테스트 제목1', '테스트 내용1', '관리자'),
('테스트 제목2', '테스트 내용2', '사용자');
