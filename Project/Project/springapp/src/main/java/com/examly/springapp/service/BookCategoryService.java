package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.domain.Page;
import java.util.List;

public interface BookCategoryService {

    BookCategory addBookCategory(BookCategory bookCategory);

    List<BookCategory> getAllBookCategories();

    BookCategory getBookCategoryById(Long id);

    BookCategory updateBookCategory(Long id, BookCategory bookCategory);

    void deleteBookCategory(Long id);

    // Pagination
    Page<BookCategory> getBookCategoriesWithPagination(int page, int size);
}
