package arias.huapaya.functional.presentation.dto;

import arias.huapaya.functional.persistence.entity.UserEntity;

public class UserFindOneDto {

    private Long id;

    private String name;

    private Boolean status;

    public UserFindOneDto() {
    }

    public UserFindOneDto(Long id, String name, Boolean status) {
        this.id = id;
        this.name = name;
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

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public UserFindOneDto (UserEntity user){
        this.id = user.getId();
        this.name = user.getName();
        this.status = user.getStatus();
    }
}
