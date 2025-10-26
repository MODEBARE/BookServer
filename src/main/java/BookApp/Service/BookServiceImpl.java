package BookApp.Service;

import BookApp.Book;
import BookApp.Messaging.BookSender;
import BookApp.Repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repo;
    private final BookSender sender;

    public BookServiceImpl(BookRepository repo, BookSender sender) {
        this.repo = repo;
        this.sender = sender;
    }

    @Override
    public void addBook(Book book) {
        repo.addBook(book);
        sender.sendBookEvent("ADD", book);
    }

    @Override
    public void updateBook(Book book) {
        repo.updateBook(book);
        sender.sendBookEvent("UPDATE", book);
    }

    @Override
    public void deleteBook(String isbn) {
        Book toDelete = repo.getBook(isbn);
        repo.deleteBook(isbn);
        if (toDelete != null) {
            sender.sendBookEvent("DELETE", toDelete);
        }
    }

    @Override
    public Book getBook(String isbn) {
        return repo.getBook(isbn);
    }

    @Override
    public List<Book> getAllBooks() {
        return repo.getAllBooks();
    }
}
