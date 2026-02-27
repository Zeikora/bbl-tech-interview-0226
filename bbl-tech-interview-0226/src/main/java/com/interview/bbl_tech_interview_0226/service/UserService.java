package com.interview.bbl_tech_interview_0226.service;

import com.interview.bbl_tech_interview_0226.exception.UserNotFoundException;
import com.interview.bbl_tech_interview_0226.model.db.UserProfileEntity;
import com.interview.bbl_tech_interview_0226.model.dto.request.UserProfileReqDto;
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

    public List<UserProfileResDto> getAll() {
        return userProfileRepository.findAll()
                .stream()
                .map(UserProfileResDto::fromEntity)
                .toList();
    }

    public UserProfileResDto getById(Long id) {
        UserProfileEntity user = userProfileRepository.findById(id)
                    .orElseThrow(() -> new UserNotFoundException(id));
        return UserProfileResDto.fromEntity(user);
    }

    public UserProfileResDto createUser(UserProfileReqDto dto) {
        UserProfileEntity user = userProfileRepository.save(UserProfileReqDto.toEntity(dto));
        log.info("User: {} created", user.getUsername());
        return UserProfileResDto.fromEntity(user);
    }

    public UserProfileResDto updateUser(Long id, UserProfileReqDto dto) {
        UserProfileEntity user = userProfileRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        user.setName(dto.getName())
                .setUsername(dto.getUsername())
                .setEmail(dto.getEmail())
                .setPhone(dto.getPhone())
                .setWebsite(dto.getWebsite());
        UserProfileEntity updatedUser = userProfileRepository.save(user);
        log.info("User: {} created", user.getUsername());
        return UserProfileResDto.fromEntity(updatedUser);
    }

    public void deleteUser(Long id) {
        if (userProfileRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userProfileRepository.deleteById(id);
        log.info("User: {} was deleted successfully", id);
    }

}
