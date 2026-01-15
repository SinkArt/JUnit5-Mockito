package app.service;

import app.entity.Book;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null || book.getTitle() == null || book.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Неможливо додати null або порожню книгу");
        }
        books.add(book);
    }

    public boolean removeBook(Book book) {
        if (book == null) return false;
        return books.remove(book);
    }

    public List<Book> getBooks() {
        // Повертаємо копію списку для безпеки даних
        return new ArrayList<>(books);
    }

    public int getBookCount() {
        return books.size();
    }
}