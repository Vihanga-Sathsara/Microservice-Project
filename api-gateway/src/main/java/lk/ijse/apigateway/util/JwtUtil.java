//package lk.ijse.apigateway.util;
//
//import io.jsonwebtoken.Jwts;
//import org.springframework.stereotype.Component;
//
//@Component
//public class JwtUtil {
//    private final String SECRET = "my-secret-key-123456";
//
//    public boolean validateToken(String token) {
//        try {
//            Jwts.parserBuilder()
//                    .setSigningKey(SECRET.getBytes())
//                    .build()
//                    .parseClaimsJws(token);
//
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//}
