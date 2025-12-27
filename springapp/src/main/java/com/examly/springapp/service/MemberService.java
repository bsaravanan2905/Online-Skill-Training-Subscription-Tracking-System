package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface MemberService {
    Member saveMember(Member member);
    Optional<Member> getMemberById(Long id);
    List<Member> getAllMembers();
    Member updateMember(Long id, Member member);
    void deleteMember(Long id);
    Page<Member> getMembersByPage(Pageable pageable);
}
