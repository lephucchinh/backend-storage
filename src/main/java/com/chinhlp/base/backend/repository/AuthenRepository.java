package com.chinhlp.base.backend.repository;

import com.chinhlp.base.backend.entitys.Authen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthenRepository extends JpaRepository<Authen, Long> {

    Authen findByUsername(String username);
}