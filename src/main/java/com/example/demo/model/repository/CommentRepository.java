@Repository // 댓글 리포지토리
public interface CommentRepository extends JpaRepository<Comment, Long> {
List<Comment> findByPostOrderByIdAsc(Post post); // 이 글의 댓글 (오래된 순)
}

boolean existsByAuthor(Member author); // 이 회원이 쓴 댓글이 있는지


