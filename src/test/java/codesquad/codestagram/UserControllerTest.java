package codesquad.codestagram;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Test
    public void 사용자_목록_페이지_테스트() throws Exception {
        ResultActions resultActions = mockMvc.perform(get("/users"))
                .andExpect(status().isOk()) // HTTP 200 응답 확인
                .andExpect(view().name("userList")) // 렌더링할 뷰 이름 확인
                .andExpect(model().attributeExists("users")) // 모델에 users 존재 여부 확인
                .andExpect(content().string(Matchers.containsString("board-item")))// HTML 내 특정 텍스트 포함 여부 확인
                .andExpect(content().string(Matchers.containsString("board-item")));// HTML 내 특정 텍스트 포함 여부 확인
    }
}
