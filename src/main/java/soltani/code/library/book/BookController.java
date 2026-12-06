package soltani.code.library.book;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;

    // Get All Books
    @GetMapping
    public List<Book> getAll()
    {
       return bookRepository.findAll();
    }

    // Get Book By ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id)
    {
       return bookRepository.findById(id).orElseThrow(
               () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
       );
    }

    // Add a Book
    @PostMapping
    public Book addBook(@Valid @RequestBody Book book)
    {
        return bookRepository.save(book);
    }

    // Update a Book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,@Valid @RequestBody Book updated)
    {
        Book existing = bookRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        existing.setTitle(updated.getTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setIsbn(updated.getIsbn());
        existing.setPublishedYear(updated.getPublishedYear());
        existing.setAvailable(updated.isAvailable());

        return bookRepository.save(existing);    }


    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id)
    {
        if (bookRepository.existsById(id))
        {
            bookRepository.deleteById(id);
        }
        else throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

}
