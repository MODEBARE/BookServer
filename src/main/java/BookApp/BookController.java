package BookApp;

import BookApp.Service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // addBook
    @PostMapping
    public void addBook(@RequestBody Book book) {
        service.addBook(book);
    }

    // updateBook
    @PutMapping("/{isbn}")
    public void updateBook(@PathVariable String isbn, @RequestBody Book book) {
        // force path ISBN to be the key
        book.setIsbn(isbn);
        service.updateBook(book);
    }

    // deleteBook
    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        service.deleteBook(isbn);
    }

    // getBook
    @GetMapping("/{isbn}")
    public Book getBook(@PathVariable String isbn) {
        return service.getBook(isbn);
    }

    // getAllBooks
    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }
}
