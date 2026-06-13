package credit_card_system.user.Service;


import credit_card_system.user.Dto.UserRequest;
import credit_card_system.user.Dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse registerUser(UserRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long id,
                            UserRequest request);

    void deleteUser(Long id);
}
