package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    @Override
    public BookCategory addBookCategory(BookCategory bookCategory) {
        return bookCategoryRepo.save(bookCategory);
    }

    @Override
    public List<BookCategory> getAllBookCategories() {
        return bookCategoryRepo.findAll();
    }

    @Override
    public BookCategory getBookCategoryById(Long id) {
        return bookCategoryRepo.findById(id).orElse(null);
    }

    @Override
    public BookCategory updateBookCategory(Long id, BookCategory bookCategory) {
        BookCategory existing = bookCategoryRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setCategoryName(bookCategory.getCategoryName());
            return bookCategoryRepo.save(existing);
        }
        return null;
    }

    @Override
    public void deleteBookCategory(Long id) {
        bookCategoryRepo.deleteById(id);
    }

    // ✅ Pagination method (MATCHES INTERFACE)
    @Override
    public Page<BookCategory> getBookCategoriesWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return bookCategoryRepo.findAll(pageable);
    }
}
