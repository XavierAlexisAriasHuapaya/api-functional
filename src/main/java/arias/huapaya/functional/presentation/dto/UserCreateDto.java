package arias.huapaya.functional.presentation.dto;

public class UserCreateDto {

    private String name;

    private String password;

    private Boolean status;

    public UserCreateDto() {
    }

    public UserCreateDto(String name, String password, Boolean status) {
        this.name = name;
        this.password = password;
        this.status = status;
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
