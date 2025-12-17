package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.repository.UserRepository;
import com.ventry.Ventry.domain.user.User;
import com.ventry.Ventry.infrastructure.entity.UserEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAUserRepository;
import com.ventry.Ventry.infrastructure.mapper.UserEntityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class UserRepositoryImplementation implements UserRepository {

    private static final Logger logger =
            LoggerFactory.getLogger(UserRepositoryImplementation.class);

    @Autowired
    JPAUserRepository jpaUserRepository;

    @Autowired
    UserEntityMapper userEntityMapper;

    @Override
    public User save(User user) {
        logger.info("UserRepository.save called");
        UserEntity entity = userEntityMapper.toEntity(user);
        UserEntity savedEntity = jpaUserRepository.save(entity);
        return userEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<User> findById(Long id) {
        Optional<UserEntity> entityOptional = jpaUserRepository.findById(id);

        if (entityOptional.isPresent()) {
            return Optional.of(userEntityMapper.toDomain(entityOptional.get()));
        }

        return Optional.empty();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        Optional<UserEntity> entityOptional =
                jpaUserRepository.findByUsername(username);

        if (entityOptional.isPresent()) {
            return Optional.of(userEntityMapper.toDomain(entityOptional.get()));
        }

        return Optional.empty();
    }

    @Override
    public List<User> findAll() {
        List<UserEntity> entityList = jpaUserRepository.findAll();
        return entityList.stream()
                .map(entity -> userEntityMapper.toDomain(entity))
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Long id) {
        return jpaUserRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaUserRepository.deleteById(id);
    }
}
