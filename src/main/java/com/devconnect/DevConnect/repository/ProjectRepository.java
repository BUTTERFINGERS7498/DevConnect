package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("SELECT DISTINCT p FROM Project p JOIN p.skills s WHERE LOWER(s) = LOWER(:skill)")
    List<Project> findBySkillIgnoreCase(@Param("skill") String skill);

    @Query("""
            SELECT DISTINCT p FROM Project p
            LEFT JOIN p.members memberId
            WHERE p.ownerId = :developerId OR memberId = :developerId
            """)
    List<Project> findByDeveloperId(@Param("developerId") Long developerId);
}
