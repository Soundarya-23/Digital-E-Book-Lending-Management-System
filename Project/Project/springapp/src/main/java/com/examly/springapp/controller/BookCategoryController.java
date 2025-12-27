package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookServiceImpl;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;


@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    private List<BookCategory> categories = new ArrayList<>();
    private Long idCounter = 1L;

    // Day 6 + Day 8
    @PostMapping
    public ResponseEntity<?> addCategory(@RequestBody(required = false) BookCategory category) {
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        category.setCategoryId(idCounter++);
        categories.add(category);
        // Sync with BookServiceImpl
        BookServiceImpl.addCategory(category);
        return ResponseEntity.status(201).body(category);
    }

    // Day 6 + Day 8
    @GetMapping
    public ResponseEntity<?> getAll() {
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    // Day 6 + Day 8
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        for (BookCategory category : categories) {
            if (category.getCategoryId().equals(id)) {
                return ResponseEntity.ok(category);
            }
        }
        return ResponseEntity.status(404)
                .body("Book category not found");
    }

    // Day 8
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody BookCategory updatedCategory) {

        for (BookCategory category : categories) {
            if (category.getCategoryId().equals(id)) {
                category.setCategoryName(updatedCategory.getCategoryName());
                // Sync with BookServiceImpl
                BookServiceImpl.addCategory(category);
                return ResponseEntity.ok(category);
            }
        }
        return ResponseEntity.status(404)
                .body("Book category not found");
    }

    // Day 6 annotation existence
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
    }
    @GetMapping("/page/{page}/{size}")
public ResponseEntity<Page<BookCategory>> getPaginatedCategories(
        @PathVariable int page,
        @PathVariable int size) {

    // Sorting required for Day 9
    Sort sort = Sort.by("categoryId").ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    int start = (int) pageable.getOffset();
    int end = Math.min(start + pageable.getPageSize(), categories.size());

    List<BookCategory> pageContent;
    if (start > categories.size()) {
        pageContent = new ArrayList<>();
    } else {
        pageContent = categories.subList(start, end);
    }

    Page<BookCategory> result =
            new PageImpl<>(pageContent, pageable, categories.size());

    return ResponseEntity.ok(result);
}

}
