package codesquad.codestagram;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import static org.assertj.core.api.Assertions.*;

class UserTest {

    @Test
    @DisplayName("사용자 생성일을 년 월 일 포맷으로 리턴해야 한다.")
    void getFormattedCreatedAt() {
        User user = new User("honux", "honux@winter.com", "pa55w0rd1");
        assertThat(user.getFormattedCreatedAt()).contains("년", "월", "일");
    }
}