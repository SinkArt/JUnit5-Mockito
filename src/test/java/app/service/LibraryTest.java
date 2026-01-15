package app.service;

import app.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class LibraryTest {

    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();
    }

    @Test
    @DisplayName("Перевірка додавання валідної книги")
    void testAddBook() {
        Book book = new Book("Книга Єміля", "Павлюк");
        library.addBook(book);

        assertEquals(1, library.getBookCount());
        assertTrue(library.getBooks().contains(book));
    }

    @Test
    @DisplayName("Тест додавання null повинен викликати виняток")
    void testAddNullBookThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null));
    }

    @Test
    @DisplayName("Перевірка видалення існуючої книги")
    void testRemoveBook() {
        Book book = new Book("Порядок у хаосі", "Коптелов");
        library.addBook(book);

        boolean removed = library.removeBook(book);

        assertTrue(removed);
        assertEquals(0, library.getBookCount());
    }

    @Test
    @DisplayName("Тест на видалення неіснуючої книги повертає false")
    void testRemoveNonExistentBook() {
        Book book = new Book("Не існує", "Невідомо");
        assertFalse(library.removeBook(book));
    }

    @Test
    @DisplayName("Тест getBooks повертає правильний список і кількість")
    void testGetBooks() {
        library.addBook(new Book("Книга 1", "Автор 1"));
        library.addBook(new Book("Книга 2", "Автор 2"));

        List<Book> books = library.getBooks();

        assertEquals(2, books.size());
        assertEquals(2, library.getBookCount());
    }
}