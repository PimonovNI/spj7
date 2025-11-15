package com.spj7.SPJ7.test;

import com.spj7.SPJ7.people.*;
import com.spj7.SPJ7.util.DatabaseSeeder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test")
public class ProjectionTestController {

    private final AddressRepository addressRepo;
    private final PersonRepository personRepo;
    private final DatabaseSeeder databaseSeeder;

    public ProjectionTestController(AddressRepository addressRepo, PersonRepository personRepo, DatabaseSeeder databaseSeeder) {
        this.addressRepo = addressRepo;
        this.personRepo = personRepo;
        this.databaseSeeder = databaseSeeder;
    }

    @PostMapping("/admin/insert-default")
    public void insertDefault() {
        databaseSeeder.insertData();
    }

    @GetMapping("/address/{state}")
    public List<AddressView> getAddressByState(@PathVariable String state) {
        return addressRepo.getAddressByState(state);
    }

    @GetMapping("/person/lastname/{name}")
    public PersonView getPersonByLastName(@PathVariable String name) {
        return personRepo.findByLastName(name);
    }

    @GetMapping("/person/firstname/{name}")
    public PersonDto getPersonByFirstName(@PathVariable String name) {
        return personRepo.findByFirstName(name);
    }
}
