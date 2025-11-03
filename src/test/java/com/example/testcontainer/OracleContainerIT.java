package com.example.testcontainer;

import com.example.testcontainer.model.Customer;
import com.example.testcontainer.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestContainerConfig.class)
class OracleContainerIT {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void findByEmail_shouldReturnCustomer_whenEmailExists() {
        // arrange
        Customer c = new Customer();
        c.setName("Alice");
        c.setEmail("alice@example.com");
        customerRepository.save(c);

        // act
        Optional<Customer> found = customerRepository.findByEmail("alice@example.com");

        // assert
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("alice@example.com");
    }

    @Test
    void findByEmail_shouldBeEmpty_whenEmailDoesNotExist() {
        Optional<Customer> found = customerRepository.findByEmail("nao-existe@example.com");
        assertThat(found).isEmpty();
    }

    @Test
    void shouldConnectAndQueryOracle() {
        Integer result = jdbcTemplate.queryForObject("SELECT 1 FROM dual", Integer.class);
        assertThat(result).isEqualTo(1);
    }
}
