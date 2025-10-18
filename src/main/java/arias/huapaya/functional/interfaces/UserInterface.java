package arias.huapaya.functional.interfaces;

import arias.huapaya.functional.persistence.entity.UserEntity;
import arias.huapaya.functional.presentation.dto.UserAllDto;
import arias.huapaya.functional.presentation.dto.UserCreateDto;
import arias.huapaya.functional.presentation.dto.UserFindOneDto;
import arias.huapaya.functional.presentation.dto.UserUpdateDto;

import java.util.List;

public interface UserInterface {

    UserEntity save(UserCreateDto dto);

    UserEntity update(UserUpdateDto dto);

    UserFindOneDto findOne(Long id);

    List<UserAllDto> findAll();

    List<UserAllDto> findAllEnable();
}
