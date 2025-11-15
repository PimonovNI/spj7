package com.spj7.SPJ7.people;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.context.jdbc.Sql.ExecutionPhase.AFTER_TEST_METHOD;

@DataJpaTest
@Sql("/projection-insert-data.sql")
@Sql(scripts = "/projection-clean-up-data.sql", executionPhase = AFTER_TEST_METHOD)
public class JpaProjectionIntegrationTest {

    @Autowired AddressRepository addressRepository;
    @Autowired PersonRepository personRepository;

    @Test
    void testClosedProjection() {
        AddressView view = addressRepository.getAddressByState("CA").get(0);
        assertThat(view.getZipCode()).isEqualTo("90001");

        PersonView p = view.getPerson();
        assertThat(p.getFirstName()).isEqualTo("John");
        assertThat(p.getLastName()).isEqualTo("Doe");
    }

    @Test
    void testOpenProjection() {
        PersonView p = personRepository.findByLastName("Doe");
        assertThat(p.getFullName()).isEqualTo("John Doe");
    }

    @Test
    void testClassProjection() {
        var dto = personRepository.findByFirstName("John");
        assertThat(dto.getFirstName()).isEqualTo("John");
        assertThat(dto.getLastName()).isEqualTo("Doe");
    }
}
