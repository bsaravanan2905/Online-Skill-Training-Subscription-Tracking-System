package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Override
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }
    
    @Override
    public Optional<Member> getMemberById(Long id) {
        return memberRepository.findById(id);
    }
    
    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
    
    @Override
    public Member updateMember(Long id, Member member) {
        member.setMemberId(id);
        return memberRepository.save(member);
    }
    
    @Override
    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }
    
    @Override
    public Page<Member> getMembersByPage(Pageable pageable) {
        return memberRepository.findAll(pageable);
    }
}