
package com.j33.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Address;
import com.j33.ecommerce.entity.User;
import com.j33.ecommerce.repository.AddressRepository;
import com.j33.ecommerce.repository.UserRepository;
import com.j33.ecommerce.service.AddressService;

@Service
@Transactional
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressServiceImpl(
            AddressRepository addressRepository,
            UserRepository userRepository) {

        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    // ADD ADDRESS
    @Override
    public Address addAddress(Long userId, Address address) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        address.setUser(user);

        return addressRepository.save(address);
    }

    // GET USER ADDRESSES
    @Override
    @Transactional(readOnly = true)
    public List<Address> getUserAddresses(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }

        return addressRepository.findByUser_Id(userId);
    }

    // UPDATE ADDRESS
    @Override
    public Address updateAddress(
            Long addressId, Address updatedAddress) {

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() ->
                        new RuntimeException("Address not found"));

        address.setFullName(updatedAddress.getFullName());
        address.setPhoneNumber(updatedAddress.getPhoneNumber());
        address.setStreet(updatedAddress.getStreet());
        address.setCity(updatedAddress.getCity());
        address.setState(updatedAddress.getState());
        address.setPostalCode(updatedAddress.getPostalCode());
        address.setCountry(updatedAddress.getCountry());

        return addressRepository.save(address);
    }

    // DELETE ADDRESS
    @Override
    public void deleteAddress(Long addressId) {

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() ->
                        new RuntimeException("Address not found"));

        addressRepository.delete(address);
    }
}
