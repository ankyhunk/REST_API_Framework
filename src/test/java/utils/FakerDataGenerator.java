package utils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import com.github.javafaker.Faker;

import model.Booking;
import model.BookingDates;

public class FakerDataGenerator {
    private static Faker faker = new Faker();
    private final static Random RANDOM = new Random();

    public static Booking generateFakeCreateBookingData() {
        String fname = faker.name().firstName();
        String lname = faker.name().lastName();
        int totalprice = RANDOM.nextInt(5000, 50000);
        boolean depositpaid = faker.bool().bool();
        BookingDates bookingDates = generateFakeBookingDates();
        String additionalneeds = faker.food().dish();
        return new Booking(fname, lname, totalprice, depositpaid,
                    bookingDates, additionalneeds);
    }

    public static Iterator<Booking> generateFakeCreateBookingData(int count) {
        List<Booking> createBookingPayloadList = new ArrayList<>();
        for (int i = 0; i < count; i++) {     
            createBookingPayloadList.add(generateFakeCreateBookingData());
        }
        return createBookingPayloadList.iterator();
    }

    private static BookingDates generateFakeBookingDates() {
        //Booking dates info can be added similarly
        String checkin = LocalDate.now().plusDays(1).toString();
        String checkout = LocalDate.now().plusDays(7).toString();
        return new BookingDates(checkin, checkout);
    }
}
