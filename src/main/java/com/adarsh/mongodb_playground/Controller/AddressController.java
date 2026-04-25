package com.adarsh.mongodb_playground.Controller;

import com.adarsh.mongodb_playground.Model.Address;
import com.adarsh.mongodb_playground.Repository.AddressRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/addresses")
public class AddressController {
    private AddressRepository addressRepository;

}
