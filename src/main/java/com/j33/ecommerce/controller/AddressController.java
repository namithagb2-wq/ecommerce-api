
package com.j33.ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.dto.AddressRequest;
import com.j33.ecommerce.entity.Address;
import com.j33.ecommerce.service.AddressService;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    // ADD ADDRESS
    @PostMapping("/{userId}")
    public ResponseEntity<Address> addAddress(
            @PathVariable Long userId,
            @RequestBody AddressRequest request) {

        Address address = new Address();

        address.setFullName(request.getFullName());
        address.setPhoneNumber(request.getPhoneNumber());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPostalCode(request.getPostalCode());
        address.setCountry(request.getCountry());

        return ResponseEntity.ok(
                addressService.addAddress(userId, address));
    }

    // GET USER ADDRESSES
    @GetMapping("/{userId}")
    public ResponseEntity<List<Address>> getUserAddresses(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                addressService.getUserAddresses(userId));
    }

    // UPDATE ADDRESS
    @PutMapping("/{addressId}")
    public ResponseEntity<Address> updateAddress(
            @PathVariable Long addressId,
            @RequestBody AddressRequest request) {

        Address updatedAddress = new Address();

        updatedAddress.setFullName(request.getFullName());
        updatedAddress.setPhoneNumber(request.getPhoneNumber());
        updatedAddress.setStreet(request.getStreet());
        updatedAddress.setCity(request.getCity());
        updatedAddress.setState(request.getState());
        updatedAddress.setPostalCode(request.getPostalCode());
        updatedAddress.setCountry(request.getCountry());

        return ResponseEntity.ok(
                addressService.updateAddress(addressId, updatedAddress));
    }

    // DELETE ADDRESS
    @DeleteMapping("/{addressId}")
    public ResponseEntity<String> deleteAddress(
            @PathVariable Long addressId) {

        addressService.deleteAddress(addressId);

        return ResponseEntity.ok(
                "Address deleted successfully");
    }
}
