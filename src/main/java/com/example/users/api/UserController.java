package com.example.users.api;

import com.example.users.api.dto.*;
import com.example.users.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Usuarios", description = "API RESTful de gestión de usuarios")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Crear usuario")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserResponse> create(@Validated @RequestBody CreateUserRequest req) {
        UserResponse res = userService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @Operation(summary = "Obtener usuario por id")
    @GetMapping("/{id}")
    public UserResponse get(@PathVariable("id") UUID id) {
        return userService.get(id);
    }

    @Operation(summary = "Listar usuarios")
    @GetMapping
    public List<UserResponse> list() {
        return userService.list();
    }

    @Operation(summary = "Actualizar usuario (PUT)")
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponse update(@PathVariable("id") UUID id, @Validated @RequestBody UpdateUserRequest req) {
        return userService.update(id, req);
    }

    @Operation(summary = "Actualizar parcialmente usuario (PATCH)")
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponse patch(@PathVariable("id") UUID id, @RequestBody PatchUserRequest req) {
        return userService.patch(id, req);
    }

    @Operation(summary = "Eliminar usuario")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") UUID id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
