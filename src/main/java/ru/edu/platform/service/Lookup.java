package ru.edu.platform.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import ru.edu.platform.model.*;
@Component
public class Lookup {
    public <E extends BaseEntity> E require(JpaRepository<E, Long> repository, Long id, String name) {
        return repository.findById(id).orElseThrow(() -> DomainException.missing(name, id));
    }
    public UserAccount role(UserAccount user, Role expected) {
        if (user.getRole() != expected) { throw DomainException.invalid("Expected role " + expected); }
        return user;
    }
}
