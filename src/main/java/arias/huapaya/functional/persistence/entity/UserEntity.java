package arias.huapaya.functional.persistence.entity;

import arias.huapaya.functional.presentation.dto.UserCreateDto;
import arias.huapaya.functional.presentation.dto.UserUpdateDto;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String password;

    private Boolean status;

    public UserEntity() {
    }

    public UserEntity(UserCreateDto dto) {
        this.name = dto.getName();
        this.password = dto.getPassword();
        this.status = dto.getStatus();
    }

    public UserEntity(UserUpdateDto dto) {
        this.id = dto.getId();
        this.name = dto.getName();
        this.password = dto.getPassword();
        this.status = dto.getStatus();
    }

    public UserEntity(Long id, String name, String password, Boolean status) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
