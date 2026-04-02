//package lk.ijse.authapi.model;
//
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
//@Document(collection = "auth_tokens")
//public class AuthModel {
//    @Id
//    private String id;
//    private String username;
//    private String accessToken;
//    private String refreshToken;
//
//    public AuthModel(String username, String accessToken, String refreshToken) {
//        this.username = username;
//        this.accessToken = accessToken;
//        this.refreshToken = refreshToken;
//    }
//}
