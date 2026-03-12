package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration().configure().addAnnotatedClass(Booking.class).buildSessionFactory()) {
            insertSampleBookings(factory);
            listAllBookings(factory);
            listBookingsByStatusPositional(factory, "CONFIRMED");
        }
    }

    private static void insertSampleBookings(SessionFactory factory) {
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            Booking b1 = new Booking("Alice", LocalDate.now().plusDays(1), "CONFIRMED", "Conference room booking");
            Booking b2 = new Booking("Bob", LocalDate.now().plusDays(3), "PENDING", "Auditorium booking");
            Booking b3 = new Booking("Carol", LocalDate.now().plusDays(7), "CONFIRMED", "Training session");

            session.persist(b1);
            session.persist(b2);
            session.persist(b3);

            session.getTransaction().commit();
            System.out.println("Inserted sample records.");
        }
    }

    private static void listAllBookings(SessionFactory factory) {
        try (Session session = factory.openSession()) {
            List<Booking> bookings = session.createQuery("from Booking", Booking.class).list();
            System.out.println("\n=== All bookings (HQL without WHERE clause) ===");
            bookings.forEach(System.out::println);
        }
    }

    private static void listBookingsByStatusPositional(SessionFactory factory, String status) {
        try (Session session = factory.openSession()) {
            List<Booking> bookings = session
                    .createQuery("from Booking b where b.status = ?1", Booking.class)
                    .setParameter(1, status)
                    .list();

            System.out.println("\n=== Bookings by status (positional parameter) [status='" + status + "'] ===");
            bookings.forEach(System.out::println);
        }
    }
}
