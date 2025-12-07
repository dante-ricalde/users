package com.example.users.service;

import com.example.users.api.dto.*;
import com.example.users.config.AppProperties;
import com.example.users.domain.PhoneEntity;
import com.example.users.domain.UserEntity;
import com.example.users.repository.UserRepository;
import com.example.users.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.regex.Pattern;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AppProperties props;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository, AppProperties props, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.props = props;
        this.jwtUtil = jwtUtil;
    }

    private void validateEmail(String email) {
        String regex = props.getValidation().getEmailRegex();
        if (regex != null && !Pattern.compile(regex).matcher(email).matches()) {
            throw new UserServiceException("El correo no tiene formato válido");
        }
    }

    private void validatePassword(String password) {
        String regex = props.getValidation().getPasswordRegex();
        if (regex != null && !Pattern.compile(regex).matcher(password).matches()) {
            throw new UserServiceException("La contraseña no cumple con la política de seguridad");
        }
    }

    private void mapPhones(UserEntity user, List<PhoneDTO> phones) {
        user.getPhones().clear();
        if (phones != null) {
            for (PhoneDTO p : phones) {
                PhoneEntity pe = new PhoneEntity();
                pe.setNumber(p.getNumber());
                pe.setCitycode(p.getCitycode());
                pe.setContrycode(p.getContrycode());
                pe.setUser(user);
                user.getPhones().add(pe);
            }
        }
    }

    private UserResponse toResponse(UserEntity e) {
        UserResponse r = new UserResponse();
        r.setId(e.getId());
        r.setName(e.getName());
        r.setEmail(e.getEmail());
        List<PhoneDTO> phones = new ArrayList<>();
        for (PhoneEntity p : e.getPhones()) {
            PhoneDTO dto = new PhoneDTO();
            dto.setNumber(p.getNumber());
            dto.setCitycode(p.getCitycode());
            dto.setContrycode(p.getContrycode());
            phones.add(dto);
        }
        r.setPhones(phones);
        r.setCreated(e.getCreated());
        r.setModified(e.getModified());
        r.setLastLogin(e.getLastLogin());
        r.setToken(e.getToken());
        r.setIsactive(e.isActive());
        return r;
    }

    @Transactional
    public UserResponse create(CreateUserRequest req) {
        validateEmail(req.getEmail());
        validatePassword(req.getPassword());
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new EmailAlreadyExistsException("El correo ya registrado");
        }
        UserEntity user = new UserEntity();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        mapPhones(user, req.getPhones());
        String token = jwtUtil.generateToken(user.getEmail());
        user.setToken(token);
        user = userRepository.save(user);
        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public UserResponse get(UUID id) {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> list() {
        List<UserResponse> out = new ArrayList<>();
        for (UserEntity e : userRepository.findAll()) {
            out.add(toResponse(e));
        }
        return out;
    }

    @Transactional
    public UserResponse update(UUID id, UpdateUserRequest req) {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
        validatePassword(req.getPassword());
        user.setName(req.getName());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        mapPhones(user, req.getPhones());
        // modified se actualiza por @PreUpdate
        return toResponse(user);
    }

    @Transactional
    public UserResponse patch(UUID id, PatchUserRequest req) {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
        if (req.getName() != null) user.setName(req.getName());
        if (req.getPassword() != null) {
            validatePassword(req.getPassword());
            user.setPassword(passwordEncoder.encode(req.getPassword()));
        }
        if (req.getPhones() != null) {
            mapPhones(user, req.getPhones());
        }
        return toResponse(user);
    }

    @Transactional
    public void delete(UUID id) {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
        userRepository.delete(user);
    }

    // Excepciones específicas del servicio
    public static class UserServiceException extends RuntimeException { public UserServiceException(String m){super(m);} }
    public static class EmailAlreadyExistsException extends RuntimeException { public EmailAlreadyExistsException(String m){super(m);} }
    public static class UserNotFoundException extends RuntimeException { public UserNotFoundException(String m){super(m);} }
}
