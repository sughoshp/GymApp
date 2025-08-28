//package com.example.gym.user;
//
//import org.junit.Test;
//
//import static org.junit.Assert.*;
//
//public class UserTest {
//    // File: gym/src/test/java/com/example/gym/user/UserTest.java
//
//
//
//        @Test
//        public void testNoArgsConstructorAndSettersAndGetters() {
//            User user = new User();
//            user.setEmail("test@example.com");
//            user.setPassword("password123");
//            user.setRole(Role.valueOf("USER"));
//            assertEquals("test@example.com", user.getUsername());
//            assertEquals("password123", user.getPassword());
//            assertEquals(Role.USER, user.getRole());
//            assertNotNull(user.getAuthorities());
//            assertTrue(user.isAccountNonExpired());
//            assertTrue(user.isAccountNonLocked());
//            assertTrue(user.isCredentialsNonExpired());
//        }
//
//        @Test
//        public void testAllArgsConstructor() {
//            User user = new User(1, "admin@example.com", "adminpass", Role.ADMIN);
//
//            assertEquals(1, user.getId());
//            assertEquals("admin@example.com", user.getUsername());
//            assertEquals("adminpass", user.getPassword());
//            assertEquals(Role.ADMIN, user.getRole());
//        }
//}
