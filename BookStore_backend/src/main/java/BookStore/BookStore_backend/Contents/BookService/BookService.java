package BookStore.BookStore_backend.Contents.BookService;

import BookStore.BookStore_backend.Contents.BookDao.BookDao;
import BookStore.BookStore_backend.Contents.BookDto.BookDivisionDto;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    private final BookDao bookDao;

    public BookService(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public boolean AddBook(BookDivisionDto bookDivisionDto){
        return bookDao.addBook(bookDivisionDto);
    }
}
