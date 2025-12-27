package com.examly.springapp.service;

import com.examly.springapp.model.Membership;
import java.util.List;
import java.util.Optional;

public interface MembershipService {
    Membership saveMembership(Membership membership);
    Optional<Membership> getMembershipById(Long id);
    List<Membership> getAllMemberships();
    Membership updateMembership(Long id, Membership membership);
    void deleteMembership(Long id);
}
