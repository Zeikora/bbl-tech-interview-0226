package com.interview.bbl_tech_interview_0226.repository;

import com.interview.bbl_tech_interview_0226.model.db.UserProfileEntity;
import com.interview.bbl_tech_interview_0226.model.dto.response.UserProfileResDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfileEntity, Long> {

    @Query(value = """
        SELECT 
            name,
            username,
            email,
            phone,
            website
        FORM user_profile
    """, nativeQuery = true)
    List<UserProfileResDto> findAllUser();
}
