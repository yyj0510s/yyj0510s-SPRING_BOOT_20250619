import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping; // User, UserDetails 등

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
@PreAuthorize("hasRole('ADMIN')") // 관리자만 실행 가능 (2차 잠금)
public Member changeRole(Long id, String newRole) { // ① void → Member
// ... 기존 코드 그대로 ...
return memberRepository.save(member); // ② 마지막 줄 : 바뀐 회원을 돌려준다
}

@PreAuthorize("hasRole('ADMIN')") // 관리자만 실행 가능 (2차 잠금)
public void deleteMember(Long id) { ... }
@Service
public class MemberService implements UserDetailsService { // 로그인을 위한 인터페이스 제공
    // ... 기존 코드 유지 ...
    @Override // 로그인 시 시큐리티가 자동 호출
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        Member member = memberRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("회원 없음 : " + username));
        return User.builder() // 시큐리티용 사용자 객체로 변환
                .username(member.getUsername())
                .password(member.getPassword()) // 암호화 값 → matches()로 비교
                .roles(member.getRole()) // USER → ROLE_USER
                .build();
    }
}

// MemberService : 로그인한 아이디로 회원 조회
public Member findByUsername(String username) {
return memberRepository.findByUsername(username)
.orElseThrow(() -> new IllegalArgumentException(
"회원이 존재하지 않습니다 : " + username));
}
// MemberController (import java.security.Principal, Member)
@GetMapping("/mypage") // 내 정보 : 로그인한 사람만
public String mypage(Principal principal, Model model) { // 현재 로그인 사용자
Member member = memberService.findByUsername(principal.getName());
model.addAttribute("member", member);
return "mypage"; // mypage.html 연결
}

// 관리자가 부여할 수 있는 권한 (화면에서 넘어온 값을 그대로 믿지 않는다)
private static final List<String> ROLES = List.of("USER", "ADMIN");
public Member changeRole(Long id, String newRole) { // ① void → Member
// ... 기존 코드 그대로 ...
return memberRepository.save(member); // ② 마지막 줄 : 바뀐 회원을 돌려준다
}

Member member = memberRepository.findById(id)
.orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않습니다."));
member.setRole(role);
memberRepository.save(member); // UPDATE (id 가 있으면 수정)
}

public void deleteMember(Long id) { // 회원 삭제
Member member = memberRepository.findById(id)
.orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않습니다."));
checkNotMe(member); // [6주차 연습문제 1]
if (postRepository.existsByAuthor(member) || commentRepository.existsByAuthor(member)) {
throw new IllegalArgumentException("작성한 글이나 댓글이 있는 회원은 삭제할 수 없습니다.");
}
memberRepository.delete(member); // DELETE
}
