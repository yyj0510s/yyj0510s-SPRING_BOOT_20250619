package com.example.demo.model.dto;
import lombok.Data;
@Data
public class PostForm { // 글쓰기·수정 화면 → 컨트롤러로 전달되는 데이터(DTO)
private String title; // 제목 (input name="title")
private String content; // 내용 (textarea name="content")
// 작성자는 받지 않는다 → 로그인한 사람으로 서버가 정한다
}

package com.example.demo.model.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.domain.Post;
@Repository // 게시글 리포지토리 : save, findAll, findById, delete 는 이미 있다
public interface PostRepository extends JpaRepository<Post, Long> {
}

// [10주차] 단계 2 : 제목 또는 내용에 검색어가 들어간 글 (JPQL)
@Query("SELECT p FROM Post p WHERE p.title LIKE %:keyword% OR p.content LIKE %:keyword%")
Page<Post> search(@Param("keyword") String keyword, Pageable pageable);

boolean existsByAuthor(Member author); // 이 회원이 쓴 글이 있는지}