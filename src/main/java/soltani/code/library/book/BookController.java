package soltani.code.library.book;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;

    @GetMapping
    public List<Book> getAll()
    {
       return bookRepository.findAll();
    }

    @PostMapping
    public Book addBook(@RequestBody Book book)
    {
        return bookRepository.save(book);
    }
}
