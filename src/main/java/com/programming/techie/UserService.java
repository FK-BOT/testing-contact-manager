package com.programming.techie;

public class UserService {

    private UserRepository userRepository;

    // Constructor — UserRepository is injected here
    // Mockito's @InjectMocks will automatically pass the mock through this constructor
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String getUserName(int id) {
        return userRepository.findById(id);
    }
}
