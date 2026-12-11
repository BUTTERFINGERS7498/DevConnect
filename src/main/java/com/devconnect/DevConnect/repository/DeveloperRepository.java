package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Developer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {

    @Query("SELECT d FROM Developer d WHERE LOWER(d.email) = LOWER(:email)")
    Optional<Developer> findByEmailIgnoreCase(@Param("email") String email);

    @Query("SELECT d FROM Developer d WHERE d.phoneNumber = :phoneNumber")
    Optional<Developer> findByPhoneNumber(@Param("phoneNumber") String phoneNumber);

    @Query("SELECT DISTINCT d FROM Developer d JOIN d.skills s WHERE LOWER(s) = LOWER(:skill)")
    List<Developer> findBySkillIgnoreCase(@Param("skill") String skill);
}
