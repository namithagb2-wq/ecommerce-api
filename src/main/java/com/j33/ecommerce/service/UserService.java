
package com.j33.ecommerce.service;

import com.j33.ecommerce.entity.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String email, String password);
}
