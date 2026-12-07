package com.mftplus.springboot07.repository;

import com.mftplus.springboot07.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person,Long> {
    List<Person> findByNameLikeAndFamilyLike(String name, String family);

}
