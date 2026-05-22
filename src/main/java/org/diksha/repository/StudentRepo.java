package org.diksha.repository;

import org.diksha.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

     List<Student> findByDeletedFalse();

    @Query("from Student  where deleted=false and id=:id")
    Optional<Student> viewActiveStudent(@Param("id") int id);
}
