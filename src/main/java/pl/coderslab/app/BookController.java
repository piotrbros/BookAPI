package pl.coderslab.app;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/books")
public class BookController {

    private BookService bookService;

    public BookController(MockBookService mockBookService) {
        this.bookService = mockBookService;
    }

    @RequestMapping("/helloBook")
    public Book helloBook() {
        return new Book(1L, "9788324631766", "Thinking in Java",
                "Bruce Eckel", "Helion", "programming");
    }

    @GetMapping("/")
    public List<Book> getBooks() {
        return bookService.getBooks();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable("id") long id) {
        return bookService.get(id).orElseThrow(() -> new NoSuchElementException("Id: " + id + " not found."));
    }

    @PostMapping("/")
    public void createBook(@RequestBody Book book) {
        bookService.add(book);
    }

    @PutMapping("/")
    public void updateBook(@RequestBody Book book) {
        bookService.update(book);
    }

    @DeleteMapping("/{id}")
    public void removeBook(@PathVariable("id") long id) {
        bookService.delete(id);
    }
}

