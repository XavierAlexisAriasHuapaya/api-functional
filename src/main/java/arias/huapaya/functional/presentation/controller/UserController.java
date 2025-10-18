package arias.huapaya.functional.presentation.controller;

import arias.huapaya.functional.persistence.entity.UserEntity;
import arias.huapaya.functional.presentation.dto.UserAllDto;
import arias.huapaya.functional.presentation.dto.UserCreateDto;
import arias.huapaya.functional.presentation.dto.UserFindOneDto;
import arias.huapaya.functional.presentation.dto.UserUpdateDto;
import arias.huapaya.functional.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping(path = "user")
@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody UserCreateDto dto){
        Map<String, Object> response = new HashMap<>();
        UserEntity user = this.userService.save(dto);
        response.put("message", "User Created");
        response.put("user", user);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<?> update(@RequestBody UserUpdateDto dto){
        Map<String, Object> response = new HashMap<>();
        UserEntity user = this.userService.update(dto);
        response.put("message", "User Updated");
        response.put("user", user);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping(path = "{id}")
    public ResponseEntity<?> findOne(@PathVariable Long id){
        Map<String, Object> response = new HashMap<>();
        UserFindOneDto user = this.userService.findOne(id);
        response.put("user", user);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> findAll(){
        Map<String, Object> response = new HashMap<>();
        List<UserAllDto> user = this.userService.findAll();
        response.put("user", user);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping(path = "enable")
    public ResponseEntity<?> findAllEnable(){
        Map<String, Object> response = new HashMap<>();
        List<UserAllDto> user = this.userService.findAllEnable();
        response.put("user", user);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
