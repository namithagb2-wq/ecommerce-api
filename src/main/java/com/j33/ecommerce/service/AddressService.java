
package com.j33.ecommerce.service;

import java.util.List;

import com.j33.ecommerce.entity.Address;

public interface AddressService {

    Address addAddress(Long userId, Address address);

    List<Address> getUserAddresses(Long userId);

    Address updateAddress(Long addressId, Address updatedAddress);

    void deleteAddress(Long addressId);
}
