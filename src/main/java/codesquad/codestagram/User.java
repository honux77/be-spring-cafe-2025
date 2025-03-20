package codesquad.codestagram;

import java.time.LocalDateTime;
import java.util.Formatter;

public class User {

    private String id;
    private String email;
    private String password;
    private LocalDateTime createdAt = LocalDateTime.now();

    public User(String id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getFormattedCreatedAt() {
        //"2025년 3월 21일
        Formatter formatter = new Formatter();
        return formatter.format("%d년 %d월 %d일 %d시 %d분", createdAt.getYear(), createdAt.getMonthValue(), createdAt.getDayOfMonth()
        ,createdAt.getHour(), createdAt.getMinute()).toString();
    }



    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
