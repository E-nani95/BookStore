package BookStore.BookStore_backend.Contents.BookDao;

import BookStore.BookStore_backend.Contents.BookDto.BookDivisionDto;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class BookDao {
    private DataSource dataSource;

    public BookDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Transactional
    public boolean addBook(BookDivisionDto bookDivisionDto){
        Connection conn;
        PreparedStatement pstmt_book;
        String sql_book= "Insert into book (d_no, b_count, b_price, b_name, b_author, b_exp) values (?,?,?,?,?,?)";
        int check_add=0;
        try {
            conn=getConnection();
            pstmt_book=conn.prepareStatement(sql_book);
            pstmt_book.setInt(1, bookDivisionDto.getDivisionDto().getD_no());
            pstmt_book.setInt(2,bookDivisionDto.getB_count());
            pstmt_book.setInt(3,bookDivisionDto.getB_price());
            pstmt_book.setString(4,bookDivisionDto.getB_name());
            pstmt_book.setString(5,bookDivisionDto.getB_author());
            pstmt_book.setString(6,bookDivisionDto.getB_exp());
            check_add+=pstmt_book.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return check_add>0;
    }

}
