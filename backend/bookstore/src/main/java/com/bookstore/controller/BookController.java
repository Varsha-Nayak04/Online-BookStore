package com.bookstore.controller;

import com.bookstore.model.Book;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController

@CrossOrigin("*")

public class BookController {

    List<Book> books = new ArrayList<>();


    // =========================
    // CONSTRUCTOR
    // =========================

    public BookController() {

        books.add(
                new Book(
                        1,
                        "Atomic Habits",
                        "James Clear",
                        499,
                        "assets/atomicHabits.png"
                )
        );

        books.add(
                new Book(
                        2,
                        "Rich Dad Poor Dad",
                        "Robert Kiyosaki",
                        399,
                        "assets/RichDadPoorDad.jpg"
                )
        );

        books.add(
                new Book(
                        3,
                        "The Alchemist",
                        "Paulo Coelho",
                        299,
                        "assets/Alchemist.jpg"
                )
        );

        books.add(
                new Book(
                        4,
                        "Deep Work",
                        "Cal Newport",
                        599,
                        "assets/deepWork.jpeg"
                )
        );

        books.add(
                new Book(
                        5,
                        "Ikigai",
                        "Hector Garcia",
                        450,
                        "assets/ikigai.jpg"
                )
        );

        books.add(
                new Book(
                        6,
                        "Think Like a Monk",
                        "Jay Shetty",
                        520,
                        "assets/ThinkLikeAMonk.jpg"
                )
        );

        books.add(
                new Book(
                        7,
                        "The Psychology of Money",
                        "Morgan Housel",
                        650,
                        "assets/PschologyOfMoney.jpg"
                )
        );

        books.add(
                new Book(
                        8,
                        "Harry Potter",
                        "J.K. Rowling",
                        799,
                        "assets/HarryPotter.jpg"
                )
        );

        books.add(
                new Book(
                        9,
                        "Do Epic Shit",
                        "Ankur Warikoo",
                        350,
                        "assets/DoEpicShit.jpg"
                )
        );

        books.add(
                new Book(
                        10,
                        "Can we be Strangers Again?",
                        "Shirjeet Shandilya",
                        300,
                        "assets/Canwebe.jpg"
                )
        );

        books.add(
                new Book(
                        11,
                        "FRIENDS",
                        "Joseph Murphy",
                        380,
                        "assets/friends.jpg"
                )
        );

        books.add(
                new Book(
                        12,
                        "The Hobbit",
                        "J.R.R Tolkien",
                        699,
                        "assets/hobbit.jpg"
                )
        );

        books.add(
                new Book(
                        13,
                        "Zero To One",
                        "Peter Thiel",
                        499,
                        "assets/zeroToOne.jpeg"
                )
        );

        books.add(
                new Book(
                        14,
                        "The 5 AM Club",
                        "Robin Sharma",
                        450,
                        "assets/5amClub.jpg"
                )
        );

        books.add(
                new Book(
                        15,
                        "Think and Grow Rich",
                        "Napoleon Hill",
                        550,
                        "assets/thinkandGrow.jpg"
                )
        );

    }


    // =========================
    // GET ALL BOOKS
    // =========================

    @GetMapping("/books")

    public List<Book> getBooks() {

        return books;

    }


    // =========================
    // GET BOOK BY ID
    // =========================

    @GetMapping("/books/{id}")

    public Book getBookById(
            @PathVariable int id
    ) {

        for(Book book : books) {

            if(book.getId() == id) {

                return book;

            }

        }

        return null;

    }

}