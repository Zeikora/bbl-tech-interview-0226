package com.interview.bbl_tech_interview_0226.service;

import com.interview.bbl_tech_interview_0226.exception.UserNotFoundException;
import com.interview.bbl_tech_interview_0226.model.db.UserProfileEntity;
import com.interview.bbl_tech_interview_0226.model.dto.response.UserProfileResDto;
import com.interview.bbl_tech_interview_0226.repository.UserProfileRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserProfileRepository userProfileRepository;

    @InjectMocks
    private UserService userService;

    // mock user

    private UserProfileEntity getUser() {
        return new UserProfileEntity()
                .setId(1L)
                .setName("MyName")
                .setUsername("user1234")
                .setEmail("name.last@mail.co")
                .setPhone("0123456789")
                .setWebsite("www.name.co");
    }

    // get by id
    @Test
    void getById_whenNotFound_shouldThrow() {
        when(userProfileRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getById(1L))
                .isInstanceOf(UserNotFoundException.class);

        verify(userProfileRepository).findById(1L);
    }

    @Test
    void getById_whenFound_shouldReturnDto() {
        when(userProfileRepository.findById(1L)).thenReturn(Optional.of(getUser()));
        UserProfileResDto dto = assertDoesNotThrow(() -> userService.getById(1L));
        assertThat(dto.getId()).isEqualTo(1L);
        assertThat(dto.getUsername()).isEqualTo("user1234");
        verify(userProfileRepository).findById(1L);
    }


    // get All
    @Test
    void getAll_shouldReturnMappedDtoList() {
        UserProfileEntity u1 = getUser();
        UserProfileEntity u2 = new UserProfileEntity()
                .setId(2L)
                .setName("Other")
                .setUsername("user2")
                .setEmail("other@mail.co")
                .setPhone("0000000000")
                .setWebsite("www.other.co");

        when(userProfileRepository.findAll()).thenReturn(List.of(u1, u2));

        List<UserProfileResDto> res = userService.getAll();

        assertThat(res).hasSize(2);
        assertThat(res.getFirst().getId()).isEqualTo(1L);
        assertThat(res.get(1).getId()).isEqualTo(2L);
        verify(userProfileRepository).findAll();
    }

    // delete user by id
    @Test
    void deleteUser_whenNotExists_shouldThrowAndNotDelete() {
        when(userProfileRepository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> userService.deleteUser(1L))
                .isInstanceOf(UserNotFoundException.class);

        verify(userProfileRepository).existsById(1L);
        verify(userProfileRepository, never()).deleteById(anyLong());
    }

    @Test
    void deleteUser_whenExists_shouldDelete() {
        when(userProfileRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> userService.deleteUser(1L));

        verify(userProfileRepository).existsById(1L);
        verify(userProfileRepository).deleteById(1L);
    }
}
