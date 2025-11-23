package com.example.demo.service;

import com.example.demo.model.Person;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PeopleService {
    private List<Person> people;

    @PostConstruct
    public void init(){
        people=new ArrayList<>();
        people.add(new Person("John", "Doe"));
        people.add(new Person("Anna", "Mucha"));
    }

    public Person getPerson(int index) {return people.get(index);}

    public void addPerson(Person p) {people.add(p);}

    public void setPerson(int index, Person p) {people.set(index, p);}

    public void removePerson(int index) {people.remove(index);}

    public List<Person> getPeople() {return people;}

    public void setPeople(List<Person> people ) {this.people=people;}

}
