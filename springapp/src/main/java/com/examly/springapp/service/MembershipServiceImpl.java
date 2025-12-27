package com.examly.springapp.service;

import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipServiceImpl implements MembershipService {
    
    @Autowired
    private MembershipRepository membershipRepository;
    
    @Override
    public Membership saveMembership(Membership membership) {
        return membershipRepository.save(membership);
    }
    
    @Override
    public Optional<Membership> getMembershipById(Long id) {
        return membershipRepository.findById(id);
    }
    
    @Override
    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }
    
    @Override
    public Membership updateMembership(Long id, Membership membership) {
        membership.setMembershipId(id);
        return membershipRepository.save(membership);
    }
    
    @Override
    public void deleteMembership(Long id) {
        membershipRepository.deleteById(id);
    }
}