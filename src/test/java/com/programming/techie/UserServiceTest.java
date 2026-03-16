package com.programming.techie;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class UserServiceTest{

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void shouldReturnUserName(){
        when(userRepository.findById(1)).thenReturn("Farhan");
        String result=userService.getUserName(1);
        assertEquals("Farhan",result);
    }
    @Test
    void shouldVerifyCall(){
        when(userRepository.findById(1)).thenReturn("Farhan");
        userService.getUserName(1);
        verify(userRepository).findById(1);
        verify(userRepository,times(1)).findById(1);
    }
    @Test
    void shouldThrowException(){
        when(userRepository.findById(99)).thenThrow(new RuntimeException("User Not Found"));
        assertThrows(RuntimeException.class,()->{
            userService.getUserName(99);
        });
    }
    @Test
    void shouldWorkWithAnyId(){
        when(userRepository.findById(anyInt())).thenReturn("Anyone");
        assertEquals("Anyone",userService.getUserName(99));
    }

}