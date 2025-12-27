package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipTypeServiceImpl implements MembershipTypeService {
    
    @Autowired
    private MembershipTypeRepository membershipTypeRepository;
    
    @Override
    public MembershipType saveMembershipType(MembershipType membershipType) {
        return membershipTypeRepository.save(membershipType);
    }
    
    @Override
    public Optional<MembershipType> getMembershipTypeById(Long id) {
        return membershipTypeRepository.findById(id);
    }
    
    @Override
    public List<MembershipType> getAllMembershipTypes() {
        return membershipTypeRepository.findAll();
    }
    
    @Override
    public MembershipType updateMembershipType(Long id, MembershipType membershipType) {
        membershipType.setTypeId(id);
        return membershipTypeRepository.save(membershipType);
    }
    
    @Override
    public void deleteMembershipType(Long id) {
        membershipTypeRepository.deleteById(id);
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByName(String typeName) {
        return membershipTypeRepository.findByTypeName(typeName);
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max) {
        return membershipTypeRepository.findByPriceRange(min, max);
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByPriceLessThan(Double price) {
        return membershipTypeRepository.findByPriceLessThan(price);
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer duration) {
        return membershipTypeRepository.findByDurationGreaterThan(duration);
    }
}