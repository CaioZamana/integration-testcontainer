package com.example.testcontainer.controller;

import com.example.testcontainer.model.Customer;
import com.example.testcontainer.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
public class CustomerController {

    private final UserService userService;

    public CustomerController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Retorna um novo usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Customer.class))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class),
                            examples = @ExampleObject(value = "Usuário não encontrado.")
                    ))
    })
    @GetMapping("/ok200")
    public ResponseEntity<Object> retrieveUser(@RequestParam String email) {
        Optional<Customer> customer = userService.getUserByEmail(email);

        if (customer.isPresent()) {
            return ResponseEntity.ok(customer.get()); // 200 com Customer no body
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Usuário não encontrado"); // 404 com String no body
        }
    }

    @Operation(
            summary = "Cria um novo usuário",
            description = "Cria um novo registro de cliente com e-mail e nome informados."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Usuário criado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Customer.class),
                            examples = @ExampleObject(
                                    value = "{ \"id\": 1, \"email\": \"test@example.com\", \"name\": \"João da Silva\" }"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "E-mail já cadastrado",
                    content = @Content(
                            schema = @Schema(implementation = String.class),
                            examples = @ExampleObject(value = "\"E-mail já existente.\"")
                    )
            )
    })
    @PostMapping("/create201")
    public ResponseEntity<?> createUser(@RequestBody Customer customer) {
        Customer newUser = userService.createCustomer(customer.getEmail(), customer.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

}
