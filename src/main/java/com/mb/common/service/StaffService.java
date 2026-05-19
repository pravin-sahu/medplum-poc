
package com.mb.common.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.dto.ForgotPasswordRequestDTO;
import com.mb.common.dto.LoginRequestDTO;
import com.mb.common.dto.LoginResponseDTO;
import com.mb.common.dto.ResetPasswordRequestDTO;
import com.mb.common.dto.StaffRequestDTO;
import com.mb.common.dto.StaffResponseDTO;
import com.mb.common.dto.StaffStatsResponseDTO;

public interface StaffService {

    LoginResponseDTO login(LoginRequestDTO dto);

    void forgotPassword(ForgotPasswordRequestDTO request);

    void resetPassword(ResetPasswordRequestDTO request);

    Page<StaffResponseDTO> getAll(Pageable pageable);

    StaffResponseDTO getById(Long id);

    StaffResponseDTO create(StaffRequestDTO request);

    StaffResponseDTO deactivate(Long id);

    StaffStatsResponseDTO getStats();

}
