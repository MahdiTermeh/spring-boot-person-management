package com.mftplus.springboot07.service;

import com.mftplus.springboot07.dto.PersonDto;
import com.mftplus.springboot07.entity.Person;
import com.mftplus.springboot07.exception.PersonNotFoundException;
import com.mftplus.springboot07.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PersonService {
    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public void save(Person person){
        personRepository.save(person);
    }

    public void update(Person person){
        personRepository.save(person);
    }

    public void deleteById(Long id){
        personRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Person findById(Long id){
        return personRepository.findById(id)
                .orElseThrow(
                        ()->new PersonNotFoundException(id)
                );
    }

    @Transactional(readOnly = true)
    public List<Person> findAll(){
        return personRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Person> findByNameAndFamily(String name, String family, boolean exactMatch){
        if(!exactMatch){
            name+="%";
            family+="%";
        }

        return personRepository.findByNameLikeAndFamilyLike(name, family);
    }

    public Person createPerson(PersonDto personDto){
        Person person= new Person(
                personDto.getName(),
                personDto.getFamily(),
                personDto.getBirthDate(),
                personDto.getMarriageStatus()
        );
        return personRepository.save(person);

    }
    public Person updatePerson(Long id,PersonDto personDto){
        Person person= findById(id);
        person.update(
                id,
                personDto.getName(),
                personDto.getFamily(),
                personDto.getBirthDate(),
                personDto.getMarriageStatus()
        );
        return person;

    }

    public Person deletePersonById(Long id){
        Person person=findById(id);
        personRepository.deleteById(id);
        return person;

    }

}
