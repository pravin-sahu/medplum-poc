package com.mb.common.service;

import java.time.LocalDateTime;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mb.common.dao.RoleDao;
import com.mb.common.dao.StaffDao;
import com.mb.common.dto.ForgotPasswordRequestDTO;
import com.mb.common.dto.LoginRequestDTO;
import com.mb.common.dto.LoginResponseDTO;
import com.mb.common.dto.ResetPasswordRequestDTO;
import com.mb.common.dto.StaffRequestDTO;
import com.mb.common.dto.StaffResponseDTO;
import com.mb.common.dto.StaffStatsResponseDTO;
import com.mb.common.entities.Role;
import com.mb.common.entities.StaffAccount;
import com.mb.common.enums.RoleName;
import com.mb.common.exception.DuplicateResourceException;
import com.mb.common.exception.InvalidRequestException;
import com.mb.common.security.JwtService;
import com.mb.common.utils.OtpUtil;
import com.mb.common.utils.PasswordUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ModelMapper modelMapper;
    private final StaffDao staffDao;
    private final PasswordEncoder passwordEncoder;
    private final RoleDao roleDao;
    private final EmailService emailService;

    @Override
    public LoginResponseDTO login(LoginRequestDTO dto) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));

        StaffAccount staff = (StaffAccount) auth.getPrincipal();

        String token = jwtService.generateToken(staff);

        return new LoginResponseDTO(token, staff.getName(), staff.getRole().getName().name());
    }

    public void forgotPassword(ForgotPasswordRequestDTO request) {
        StaffAccount staff = staffDao.findByEmail(request.getEmail());

        String otp = OtpUtil.generateOtp();

        staff.setOtp(otp);
        staff.setOtpExpiresAt(LocalDateTime.now().plusMinutes(10));
        staffDao.save(staff);

        emailService.sendOtpEmail(staff.getEmail(), staff.getName(), otp);
    }

    public void resetPassword(ResetPasswordRequestDTO request) {
        StaffAccount staff = staffDao.findByEmail(request.getEmail());

        if (staff.getOtp() == null || staff.getOtpExpiresAt() == null) {
            throw new InvalidRequestException("No OTP requested. Please request OTP first");
        }

        if (LocalDateTime.now().isAfter(staff.getOtpExpiresAt())) {
            throw new InvalidRequestException("OTP has expired. Please request a new one");
        }

        if (!staff.getOtp().equals(request.getOtp())) {
            throw new InvalidRequestException("Invalid OTP");
        }

        staff.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));

        staff.setOtp(null);
        staff.setOtpExpiresAt(null);
        staffDao.save(staff);
    }

    public Page<StaffResponseDTO> getAll(Pageable pageable) {
        return staffDao.findAll(pageable)
                .map(t -> {
                    StaffResponseDTO response = modelMapper.map(t, StaffResponseDTO.class);

                    response.setRole(t.getRole().getName().name());

                    return response;
                });

    }

    public StaffResponseDTO getById(Long id) {
        StaffAccount staff = staffDao.findById(id);

        return toResponseDTO(staff);
    }

    public StaffResponseDTO create(StaffRequestDTO request) {

        if (staffDao.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException("User with " + request.getEmail() + " Already exist!");

        }

        Role role = roleDao
                .findByName(RoleName.valueOf(request.getRole()));

        String tempPassword = PasswordUtil.generateTempPassword();

        StaffAccount staff = new StaffAccount();
        staff.setName(request.getName());
        staff.setEmail(request.getEmail());
        staff.setPasswordHash(passwordEncoder.encode(tempPassword));
        staff.setRole(role);
        staff.setActive(true);

        StaffAccount saved = staffDao.save(staff);

        emailService.sendWelcomeEmail(saved.getEmail(), saved.getName(), tempPassword);

        return toResponseDTO(saved);
    }

    public StaffResponseDTO deactivate(Long id) {
        StaffAccount staff = staffDao.findById(id);

        staff.setActive(false);
        return toResponseDTO(staffDao.save(staff));
    }

    private StaffResponseDTO toResponseDTO(StaffAccount staff) {
        StaffResponseDTO dto = new StaffResponseDTO();
        dto.setId(staff.getId());
        dto.setName(staff.getName());
        dto.setEmail(staff.getEmail());
        dto.setRole(staff.getRole().getName().name());
        dto.setActive(staff.isActive());

        return dto;
    }

    public StaffStatsResponseDTO getStats() {
        return new StaffStatsResponseDTO(
                staffDao.countAll(),
                staffDao.countByRole(RoleName.ROLE_ADMIN),
                staffDao.countActive());
    }
}