package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import java.util.List;
import java.util.Optional;

public interface MembershipTypeService {
    MembershipType saveMembershipType(MembershipType membershipType);
    Optional<MembershipType> getMembershipTypeById(Long id);
    List<MembershipType> getAllMembershipTypes();
    MembershipType updateMembershipType(Long id, MembershipType membershipType);
    void deleteMembershipType(Long id);
    List<MembershipType> getMembershipTypesByName(String typeName);
    List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max);
    List<MembershipType> getMembershipTypesByPriceLessThan(Double price);
    List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer duration);
}
