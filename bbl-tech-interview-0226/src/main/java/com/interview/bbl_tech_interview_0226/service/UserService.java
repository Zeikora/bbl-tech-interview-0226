package com.interview.bbl_tech_interview_0226.service;

import com.interview.bbl_tech_interview_0226.model.dto.response.UserProfileResDto;
import com.interview.bbl_tech_interview_0226.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserProfileRepository userProfileRepository;

    public List<UserProfileResDto> getAllUser() {
        try {
            return userProfileRepository.findAllUser();
        } catch (Exception e) {
            log.info("Error occurred while retrieving data from database");
        }
    }

}
