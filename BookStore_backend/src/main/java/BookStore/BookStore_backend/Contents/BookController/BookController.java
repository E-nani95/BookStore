package BookStore.BookStore_backend.Contents.BookController;

import BookStore.BookStore_backend.Contents.BookDto.BookDivisionDto;
import BookStore.BookStore_backend.Contents.BookService.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/AddBook")
    public ResponseEntity<String> AddBook(@RequestBody BookDivisionDto bookDivisionDto){
        // ===== 디버깅 코드 추가 =====
        System.out.println("Controller에 들어온 데이터: " + bookDivisionDto);
        if (bookDivisionDto != null) {
//            System.out.println("b_no: " + bookDivisionDto.getDivisionDto().getD_no());
            System.out.println("b_name: " + bookDivisionDto.getB_name());
            System.out.println("b_count: " + bookDivisionDto.getB_count());
            // 여기서 divisionDto가 null인지 확인하는 것이 핵심입니다.
            System.out.println("divisionDto 객체: " + bookDivisionDto.getDivisionDto());
        }
        // ===========================

        boolean check_Add = bookService.AddBook(bookDivisionDto);
        if(check_Add){
            return ResponseEntity.status(HttpStatus.CREATED).body("{\"Message\" : \"Success\"}");
        }else {
            return ResponseEntity.status(HttpStatus.CREATED).body("{\"Message\" : \"Fail\"}");
        }
    }
}
