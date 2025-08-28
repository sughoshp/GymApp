package com.example.gym.services;

import com.example.gym.dto.BookingsDTO;
import com.example.gym.models.Bookings;
import com.example.gym.models.Classes;
import com.example.gym.models.Payments;
import com.example.gym.models.Userinfo;
import com.example.gym.repository.BookingRepo;
import com.example.gym.repository.ClassesRepo;
import com.example.gym.repository.PaymentsRepo;
import com.example.gym.repository.UserInfoRepository;
import com.example.gym.security.AuthService;
import com.example.gym.user.User;
import com.example.gym.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingsService {
    private final BookingRepo bookingRepo;
    private final AuthService authService;
    private final UserInfoRepository userInfoRepository;
    private final ClassesRepo classesRepo;
    private final PaymentsRepo paymentsRepo;

    public List<BookingsDTO> getAllBookings() {
        Userinfo currentUserInfo = userInfoRepository.findById(authService.getCurrentUser())
                .orElseThrow();
        List<Bookings> bookings = currentUserInfo.getBookings();
        List<BookingsDTO> bookingDTOs = new ArrayList<>();
        for (Bookings booking : bookings) {
            BookingsDTO bookingDTO = mapThisDTO(booking);
            bookingDTOs.add(bookingDTO);
        }
        return bookingDTOs;
    }

    public Bookings getBookingById(int id) {
        return null;
    }

//    public BookingsDTO createBooking(Bookings booking, List<Integer> classIds) {
//        Userinfo currentUserInfo = userInfoRepository.findById(authService.getCurrentUser())
//                .orElseThrow();
//        List<Classes> classes = classesRepo.findAllById(classIds);
//        booking.setClasses(classes);
//        List<Bookings> updatedBookings = new ArrayList<>(currentUserInfo.getBookings());
//        updatedBookings.add(booking);
//        currentUserInfo.setBookings(updatedBookings);
//        userInfoRepository.save(currentUserInfo);
//        List<Userinfo> userinfos = booking.getUsers();
//        if (userinfos == null) {
//            userinfos = new ArrayList<>();
//        }
//        userinfos.add(currentUserInfo);// Save the updated user info
//        booking.setUsers(userinfos); // Set the current user as the booking user
//        bookingRepo.save(booking);
//
//        Payments payments = new Payments();
//        payments.setStatus("Pending");
//        payments.setAmount(booking.getClasses().stream().mapToLong(c -> c.getPrice()).sum());
//        payments.setBookings(booking); // Set the reverse relationship
//        payments.setMemberships(currentUserInfo.getMembership()); // Associate the payment with the user's membership
//        payments.setDate(java.time.LocalDate.now().toString()); // Set the payment date
//        payments.setTransactionId(java.util.UUID.randomUUID().toString()); // Generate a new transaction ID
//        payments.setPaymentMethod("Online"); // Set a default payment method
//        payments.setStatus("Pending"); // Set initial payment status
//        paymentsRepo.save(payments);
//        booking.setPayments(payments); // Associate the payment with the booking
//        bookingRepo.save(booking);// Save the payment
//
//        return mapThisDTO(booking); // Return the created booking
//    }
public BookingsDTO createBooking(Bookings booking, List<Integer> classIds) {
    // Get current user info
    Userinfo currentUserInfo = userInfoRepository.findById(authService.getCurrentUser())
            .orElseThrow();

    // Set classes for the booking
    List<Classes> classes = classesRepo.findAllById(classIds);
    booking.setClasses(classes);

    // Set users for the booking (initialize if null)
    List<Userinfo> userinfos = booking.getUsers();
    if (userinfos == null) {
        userinfos = new ArrayList<>();
    }
    userinfos.add(currentUserInfo);
    booking.setUsers(userinfos);

    // Save booking first to generate ID
    bookingRepo.save(booking);

    // Create and save payment
    Payments payments = new Payments();
    payments.setStatus("Pending");
    payments.setAmount(classes.stream().mapToLong(Classes::getPrice).sum());
    payments.setBookings(booking);
    if (currentUserInfo.getMembership() != null) {
        payments.setMemberships(currentUserInfo.getMembership());
    }
    payments.setDate(java.time.LocalDate.now().toString());
    payments.setTransactionId(java.util.UUID.randomUUID().toString());
    payments.setPaymentMethod("Online");
    paymentsRepo.save(payments);
    return mapThisDTO(booking);
}

    private BookingsDTO mapThisDTO(Bookings booking) {
        BookingsDTO bookingDTO = new BookingsDTO();
        bookingDTO.setId(booking.getId());
        bookingDTO.setUserIds(booking.getUsers().stream().map(Userinfo::getId).toList());
        bookingDTO.setClassesId(
                booking.getClasses().stream().map(Classes::getId).toList()
        ); // Assuming single class for simplicity
        if (booking.getPayments() != null) {
        bookingDTO.setPaymentsId(booking.getPayments().getId());}
        else {
            bookingDTO.setPaymentsId(-1);
        }
        return bookingDTO;
    }

    public Bookings updateBooking(int id, Bookings booking) {
        return null;
    }

    public void deleteBooking(int id) {
    }
}
