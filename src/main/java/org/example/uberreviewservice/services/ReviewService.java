package org.example.uberreviewservice.services;

import jakarta.transaction.Transactional;
import org.example.uberreviewservice.models.Booking;
import org.example.uberreviewservice.models.Driver;
import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.repositories.DriverRepository;
import org.example.uberreviewservice.repositories.ReviewRespository;
import org.example.uberreviewservice.repositories.BookingRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ReviewService implements CommandLineRunner {

    private final BookingRepository bookingRepository;
    private final DriverRepository driverRepository;
    private ReviewRespository reviewRespository;

    // constructor based dependency injection
    public ReviewService(ReviewRespository reviewRespository, BookingRepository bookingRepository, DriverRepository driverRepository) {
        this.reviewRespository = reviewRespository;
        this.bookingRepository = bookingRepository;
        this.driverRepository = driverRepository;
    }

    @Override
    @Transactional                 // this is to solve n+1 problem by executing only 2 queries with @Fetch annotation
    public void run(String... args) throws Exception {
        System.out.println("************************");

        Review r = Review.builder()
                .content("Amazing ride")
             //   .createdAt(new Date())                   no needed as auto handled by jpa audit entitylisteners
             //    .updatedAt(new Date())
                .rating(5.0).build();                         // plain java object creation

//        Booking b = Booking.builder()
//                .review(r)
//                .endTime(new Date()).build();
//
//        bookingRepository.save(b);
        reviewRespository.save(r);                     // several methods are provided by spring data jpa

        System.out.println(r);

//        List<Review> reviews = reviewRespository.findAll();
//        for (Review review : reviews) {
//            System.out.println(review.getContent());
//        }


//        Optional<Driver> driver = driverRepository.findById(1L);
//        if (driver.isPresent()) {
//            System.out.println(driver.get().getName());
//            List<Booking> bk = driver.get().getBookings();
//
//            for (Booking booking : bk) {
//                System.out.println(booking.getId());
//            }
//        }

//        Optional<Driver> d = driverRepository.rawFindByIdAndLicenseNumber(1L, "DL1A4567");
//        System.out.println(d.get().getName());


//        // hibernate query method call
//        Optional<Driver> d = driverRepository.hqlFindByIdAndLicenseNumber(1L, "DL1A4567");
//        System.out.println(d.get().getName());



        // n + 1 problem
        List<Long> driverIds = new ArrayList<>(Arrays.asList(1L, 2L, 3L, 4L, 5L, 6L, 7L));
        List<Driver> drivers = driverRepository.findAllByIdIn(driverIds);

        for(Driver driver : drivers){
            List<Booking> bookings = driver.getBookings();
            bookings.forEach(booking -> System.out.println(booking.getId()));
        }
    }
}
