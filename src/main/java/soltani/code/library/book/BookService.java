package soltani.code.library.book;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    // Get All Books
    public List<Book> getAll()
    {
        return bookRepository.findAll();
    }

    // Get Book By ID
    public Book getById(Long id)
    {
        return bookRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );
    }

    // Add a Book
    public Book create(Book book)
    {
        return bookRepository.save(book);
    }

    // Update a Book
    public Book update(Long id,Book updated)
    {
        Book existing = getById(id);

        existing.setTitle(updated.getTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setIsbn(updated.getIsbn());
        existing.setPublishedYear(updated.getPublishedYear());
        existing.setAvailable(updated.isAvailable());

        return bookRepository.save(existing);
    }


    public void delete(Long id)
    {
        if (bookRepository.existsById(id))
        {
            bookRepository.deleteById(id);
        }
        else throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

     public Page<Book> search(String title, Pageable pageable)
     {
        return bookRepository.findByTitleContainingIgnoreCase(title, pageable);
     }

}
