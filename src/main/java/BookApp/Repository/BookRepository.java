package BookApp.Repository;

import BookApp.Book;

import java.util.Collection;
import java.util.List;

public interface BookRepository {
    void addBook(Book book);
    void updateBook(Book book);
    void deleteBook(String isbn);
    Book getBook(String isbn);
    List<Book> getAllBooks();
}