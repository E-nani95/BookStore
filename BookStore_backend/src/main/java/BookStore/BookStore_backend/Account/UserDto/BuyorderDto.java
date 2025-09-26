package BookStore.BookStore_backend.Account.UserDto;

import java.sql.Date;

/*
    //column 설명
    o_no      -- 주문 번호
    u_no      -- 사용자 번호 (FK)
    b_no      -- 책 번호 (FK)
    o_date    -- 주문 날짜
    o_count   -- 주문 수량
    PRIMARY KEY(o_no),
    FOREIGN KEY(u_no) REFERENCES user(u_no),
    FOREIGN KEY(b_no) REFERENCES book(b_no)

 */


public class BuyorderDto {
    int o_no, u_no, b_no, o_count;
    Date o_date;
}

