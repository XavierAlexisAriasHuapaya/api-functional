package arias.huapaya.functional.service;

import arias.huapaya.functional.interfaces.UserInterface;
import arias.huapaya.functional.persistence.entity.UserEntity;
import arias.huapaya.functional.persistence.repository.UserRepository;
import arias.huapaya.functional.presentation.dto.UserAllDto;
import arias.huapaya.functional.presentation.dto.UserCreateDto;
import arias.huapaya.functional.presentation.dto.UserFindOneDto;
import arias.huapaya.functional.presentation.dto.UserUpdateDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class UserService implements UserInterface {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    @Override
    public UserEntity save(UserCreateDto dto) {
        Function<UserCreateDto, UserEntity> toEntity = UserEntity::new;

        return Optional.ofNullable(dto)
                .map(toEntity)
                .map(userRepository::save)
                .orElseThrow(() -> new RuntimeException("User registration error."));
    }

    @Transactional
    @Override
    public UserEntity update(UserUpdateDto dto) {
        Function<UserUpdateDto, UserEntity> toEntity = UserEntity::new;

        return Optional.ofNullable(dto)
                .map(toEntity)
                .map(userRepository::save)
                .orElseThrow(() -> new RuntimeException("User updated error."));
    }

    @Transactional(readOnly = true)
    @Override
    public UserFindOneDto findOne(Long id) {
        Function<UserEntity, UserFindOneDto> toOne = UserFindOneDto::new;
        return userRepository.findById(id)
                .map(toOne)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Transactional(readOnly = true)
    @Override
    public List<UserAllDto> findAll() {
        Function<UserEntity, UserAllDto> toAll = UserAllDto::new;
        return this.userRepository.findAll()
                .stream()
                .map(toAll)
                .toList();
    }

    @Override
    public List<UserAllDto> findAllEnable() {
        Function<UserEntity, UserAllDto> toAll = UserAllDto::new;
        return this.userRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(UserEntity::getId).reversed())
                .sorted(Comparator.comparing((UserEntity u) -> u.getName().charAt(0)).reversed())
                .filter(UserEntity::getStatus)
                .map(toAll)
                .toList();
    }

}
