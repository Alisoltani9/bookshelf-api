package soltani.code.library.book;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // Get All Books
    @GetMapping
    public Page<Book> getAll(@RequestParam(defaultValue = "") String title, Pageable pageable)
    {
        return bookService.search(title, pageable);
    }

    // Get Book By ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id)
    {
       return bookService.getById(id);
    }

    // Add a Book
    @PostMapping
    public Book addBook(@Valid @RequestBody Book book)
    {
        return bookService.create(book);
    }

    // Update a Book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,@Valid @RequestBody Book updated)
    {

        return bookService.update(id, updated);
    }


    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id)
    {
        bookService.delete(id);
    }

}
