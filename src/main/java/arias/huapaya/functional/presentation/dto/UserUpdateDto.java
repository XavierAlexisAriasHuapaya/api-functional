package arias.huapaya.functional.presentation.dto;

public class UserUpdateDto {

    private Long id;

    private String name;

    private String password;

    private Boolean status;

    public UserUpdateDto() {
    }

    public UserUpdateDto(Long id, String name, String password, Boolean status) {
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

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
