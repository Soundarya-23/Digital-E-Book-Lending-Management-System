package com.examly.springapp.service;

import com.examly.springapp.model.Book;
import com.examly.springapp.model.BookCategory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private static final List<Book> books = new ArrayList<>();
    private static final List<BookCategory> categories = new ArrayList<>();
    private static long counter = 1;
    private static long categoryCounter = 1;

    // Helper method to sync categories (for testing purposes)
    public static void addCategory(BookCategory category) {
        if (category.getCategoryId() == null) {
            category.setCategoryId(categoryCounter++);
        }
        // Remove existing category with same ID
        categories.removeIf(c -> c.getCategoryId().equals(category.getCategoryId()));
        categories.add(category);
    }

    public static BookCategory getCategoryById(Long id) {
        return categories.stream()
                .filter(c -> c.getCategoryId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // ================= Day 10 =================

    @Override
    public Book addBook(Book book) {
        book.setBookId(counter++);
        // If book has a category with only ID, populate the full category info
        if (book.getBookCategory() != null && book.getBookCategory().getCategoryId() != null) {
            BookCategory fullCategory = getCategoryById(book.getBookCategory().getCategoryId());
            if (fullCategory != null) {
                book.setBookCategory(fullCategory);
            }
        }
        books.add(book);
        return book;
    }

    @Override
    public List<Book> getAllBooks() {
        return books;
    }

    @Override
    public Book getBookById(Long id) {
        for (Book b : books) {
            if (b.getBookId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existing = getBookById(id);
        if (existing != null) {
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            existing.setAvailable(book.isAvailable());
            // If book has a category with only ID, populate the full category info
            if (book.getBookCategory() != null && book.getBookCategory().getCategoryId() != null) {
                BookCategory fullCategory = getCategoryById(book.getBookCategory().getCategoryId());
                if (fullCategory != null) {
                    existing.setBookCategory(fullCategory);
                } else {
                    existing.setBookCategory(book.getBookCategory());
                }
            } else {
                existing.setBookCategory(book.getBookCategory());
            }
        }
        return existing;
    }

    // ================= Day 12 =================

    @Override
    public List<Book> getBooksByCategoryName(String categoryName) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getBookCategory() != null &&
                b.getBookCategory().getCategoryName() != null &&
                b.getBookCategory().getCategoryName().equals(categoryName)) {
                result.add(b);
            }
        }
        return result;
    }

    @Override
    public List<Book> getBookByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().equals(title)) {
                result.add(b);
            }
        }
        return result;
    }
}

