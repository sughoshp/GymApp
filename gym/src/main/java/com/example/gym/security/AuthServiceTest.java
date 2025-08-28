//package com.example.gym.security;
//
//import com.example.gym.dto.LoginRequestDTO;
//import com.example.gym.dto.LoginResponseDTO;
//import com.example.gym.dto.SignupRequestDTO;
//import com.example.gym.user.User;
//import com.example.gym.user.UserRepository;
//import org.junit.Test;
//import org.junit.jupiter.api.BeforeEach;import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import java.net.URI;
//import java.util.Optional;
//
//public class AuthServiceTest {
//
//    @Mock
//    private AuthenticationManager authenticationManager;
//
//    @Mock
//    private UserRepository userRepository;
//
//    @Mock
//    private Authentication authentication;
//
//    @InjectMocks
//    private AuthService authService;
//
//    @BeforeEach
//    public void setUp() {
//        MockitoAnnotations.openMocks(this);
//        authService = new AuthService(authenticationManager, userRepository);
//    }
//
//    @Test
//    public void testLogin_Success() {
//        LoginRequestDTO loginRequest = new LoginRequestDTO();
//        // set username and password as needed
//
//        User user = mock(User.class);
//        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(authentication);
//        when(authentication.getPrincipal()).thenReturn(user);
//        when(user.getId()).thenReturn(1L);
//
//        LoginResponseDTO response = authService.login(loginRequest);
//
//        assertNotNull(response);
//        assertEquals(1L, response.getUserId());
//    }
//
//    @Test
//    public void testSignup_Success() {
//        SignupRequestDTO signupRequest = new SignupRequestDTO();
//        // set username and password as needed
//
//        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
//        User user = mock(User.class);
//        when(userRepository.save(any(User.class))).thenReturn(user);
//        when(user.getId()).thenReturn(1L);
//        when(user.getUsername()).thenReturn("testuser");
//
//        URI uri = authService.signup(signupRequest);
//
//        assertNotNull(uri);
//    }
//
//    @Test
//    public void testSignup_UserAlreadyExists() {
//        SignupRequestDTO signupRequest = new SignupRequestDTO();
//        // set username as needed
//
//        User existingUser = mock(User.class);
//        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(existingUser));
//
//        assertThrows(RuntimeException.class, () -> authService.signup(signupRequest));
//    }
//}