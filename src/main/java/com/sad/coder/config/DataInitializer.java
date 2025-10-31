package com.sad.coder.config;

import com.sad.coder.entity.Book;
import com.sad.coder.entity.Borrower;
import com.sad.coder.entity.Borrower.MembershipType;
import com.sad.coder.entity.FinePolicy;
import com.sad.coder.repository.BookRepository;
import com.sad.coder.repository.BorrowerRepository;
import com.sad.coder.repository.FinePolicyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
@ConditionalOnProperty(name = "app.data.seed", havingValue = "true", matchIfMissing = false)
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;
    private final FinePolicyRepository finePolicyRepository;

    @Override
    public void run(String... args) {
        if (bookRepository.count() == 0) {
            seedBooks();
        }
        if (borrowerRepository.count() == 0) {
            seedBorrowers();
        }
        if (finePolicyRepository.count() == 0) {
            seedFinePolicies();
        }
    }

    private void seedBooks() {
        List<Book> books = List.of(
                // Thriller category (same author for two books)
                Book.builder().title("The Silent Patient").author("Alex Michaelides").category("Thriller")
                        .totalCopies(10).availableCopies(10).isAvailable(true).build(),
                Book.builder().title("The Fury").author("Alex Michaelides").category("Thriller")
                        .totalCopies(9).availableCopies(9).isAvailable(true).build(),

                // Self-Help (two books, same category)
                Book.builder().title("Atomic Habits").author("James Clear").category("Self-Help")
                        .totalCopies(12).availableCopies(12).isAvailable(true).build(),
                Book.builder().title("Deep Work").author("Cal Newport").category("Self-Help")
                        .totalCopies(8).availableCopies(8).isAvailable(true).build(),

                // Sci-Fi (two books, different authors)
                Book.builder().title("Dune").author("Frank Herbert").category("Sci-Fi")
                        .totalCopies(15).availableCopies(15).isAvailable(true).build(),
                Book.builder().title("Project Hail Mary").author("Andy Weir").category("Sci-Fi")
                        .totalCopies(11).availableCopies(11).isAvailable(true).build(),

                // Fiction (two books)
                Book.builder().title("1984").author("George Orwell").category("Fiction")
                        .totalCopies(20).availableCopies(20).isAvailable(true).build(),
                Book.builder().title("To Kill a Mockingbird").author("Harper Lee").category("Fiction")
                        .totalCopies(12).availableCopies(12).isAvailable(true).build(),

                // Philosophy (two by same author)
                Book.builder().title("The Alchemist").author("Paulo Coelho").category("Philosophy")
                        .totalCopies(8).availableCopies(8).isAvailable(true).build(),
                Book.builder().title("Brida").author("Paulo Coelho").category("Philosophy")
                        .totalCopies(9).availableCopies(9).isAvailable(true).build(),

                // Biography / Memoir
                Book.builder().title("Becoming").author("Michelle Obama").category("Biography")
                        .totalCopies(10).availableCopies(10).isAvailable(true).build(),
                Book.builder().title("Educated").author("Tara Westover").category("Memoir")
                        .totalCopies(9).availableCopies(9).isAvailable(true).build(),

                // History & Philosophy (same author, different category)
                Book.builder().title("Sapiens").author("Yuval Noah Harari").category("History")
                        .totalCopies(14).availableCopies(14).isAvailable(true).build(),
                Book.builder().title("Homo Deus").author("Yuval Noah Harari").category("Philosophy")
                        .totalCopies(13).availableCopies(13).isAvailable(true).build(),

                // Classic
                Book.builder().title("The Great Gatsby").author("F. Scott Fitzgerald").category("Classic")
                        .totalCopies(13).availableCopies(13).isAvailable(true).build(),

                // Finance
                Book.builder().title("Rich Dad Poor Dad").author("Robert Kiyosaki").category("Finance")
                        .totalCopies(10).availableCopies(10).isAvailable(true).build()
        );

        bookRepository.saveAll(books);
        log.info("----- {} sample books inserted.", books.size());
    }

    private void seedBorrowers() {
        List<Borrower> borrowers = List.of(
                Borrower.builder().name("Alice").email("alice@example.com").membershipType(MembershipType.BASIC).maxBorrowLimit(2).build(),
                Borrower.builder().name("Bob").email("bob@example.com").membershipType(MembershipType.PREMIUM).maxBorrowLimit(5).build(),
                Borrower.builder().name("Charlie").email("charlie@example.com").membershipType(MembershipType.BASIC).maxBorrowLimit(2).build(),
                Borrower.builder().name("Diana").email("diana@example.com").membershipType(MembershipType.PREMIUM).maxBorrowLimit(5).build(),
                Borrower.builder().name("Ethan").email("ethan@example.com").membershipType(MembershipType.BASIC).maxBorrowLimit(2).build()
        );
        borrowerRepository.saveAll(borrowers);
        log.info("------ {} sample borrowers inserted.",borrowers.size());
    }

    private void seedFinePolicies() {
        List<FinePolicy> finePolicies = List.of(
                FinePolicy.builder().category("Fiction").finePerDay(20.0).build(),
                FinePolicy.builder().category("Thriller").finePerDay(30.0).build(),
                FinePolicy.builder().category("Sci-Fi").finePerDay(25.0).build(),
                FinePolicy.builder().category("Philosophy").finePerDay(50.0).build(),
                FinePolicy.builder().category("Biography").finePerDay(75.0).build()
        );
        finePolicyRepository.saveAll(finePolicies);
        log.info("------ {} fine policies inserted.", finePolicies.size());
    }
}
