package BookApp.Repository;


import BookApp.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BookRepositoryImpl implements BookRepository {

    private final Map<String, Book> db = new HashMap<>();

    public BookRepositoryImpl() {
        // seed with 1-2 books so GET works immediately
        Book sample = new Book("1111", "Robert Martin", "Clean Code", 45.0);
        Book sample2 = new Book("2222", "Craig Walls", "Spring in Action", 55.0);
        db.put(sample.getIsbn(), sample);
        db.put(sample2.getIsbn(), sample2);
    }

    @Override
    public void addBook(Book book) {
        db.put(book.getIsbn(), book);
    }

    @Override
    public void updateBook(Book book) {
        db.put(book.getIsbn(), book); // same as add: overwrite
    }

    @Override
    public void deleteBook(String isbn) {
        db.remove(isbn);
    }

    @Override
    public Book getBook(String isbn) {
        return db.get(isbn);
    }

    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(db.values());
    }
}
