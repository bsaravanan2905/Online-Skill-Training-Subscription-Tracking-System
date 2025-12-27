package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.MembershipType;
import java.util.List;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.typeName = :typeName")
    List<MembershipType> findByTypeName(@Param("typeName") String typeName);
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.price BETWEEN :min AND :max")
    List<MembershipType> findByPriceRange(@Param("min") Double min, @Param("max") Double max);
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.price < :price")
    List<MembershipType> findByPriceLessThan(@Param("price") Double price);
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.durationInMonths > :duration")
    List<MembershipType> findByDurationGreaterThan(@Param("duration") Integer duration);
}
