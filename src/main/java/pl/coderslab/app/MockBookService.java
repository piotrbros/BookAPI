package pl.coderslab.app;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class MockBookService implements BookService {

    private List<Book> list;
    private static Long nextId = 4L;

    public MockBookService() {
        list = new ArrayList<>();
        list.add(new Book(1L, "9788324631766", "Thinking in Java", "Bruce Eckel", "Helion", "programming"));
        list.add(new Book(2L, "9788324627738", "Rusz glowa Java.", "Sierra Kathy, Bates Bert", "Helion",
                "programming"));
        list.add(new Book(3L, "9780130819338", "Java 2. Podstawy", "Cay Horstmann, Gary Cornell", "Helion",
                "programming"));
    }

    public List<Book> getBooks() {
        return list;
    }

    public void add(Book book) {
        book.setId(nextId++);
        list.add(book);
    }

    public Optional<Book> get(Long id) {
        return list.stream()
                .filter(b -> b.getId() == id)
                .findFirst();
    }

    public void update(Book book) {

        Book existingBook = get(book.getId()).orElseThrow(() ->
                new NoSuchElementException("Id: " + book.getId() + " not found."));

        existingBook.setType(book.getType());
        existingBook.setPublisher(book.getPublisher());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setTitle(book.getTitle());
    }

}
