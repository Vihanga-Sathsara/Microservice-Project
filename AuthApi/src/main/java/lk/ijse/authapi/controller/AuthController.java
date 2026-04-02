//package lk.ijse.authapi.controller;
//
//import lk.ijse.authapi.dto.LoginRequestDto;
//import lk.ijse.authapi.dto.LoginResponseDto;
//import lk.ijse.authapi.model.AuthModel;
//import lk.ijse.authapi.service.AuthService;
//import lombok.AllArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("auth")
//@AllArgsConstructor
//public class AuthController {
//    private final AuthService authService;
//
//    @PostMapping("/login")
//    public LoginResponseDto login(@RequestBody LoginRequestDto request) {
//        return authService.login(request);
//    }
//
//    @PostMapping("/register")
//    public String register(@RequestBody LoginRequestDto request){
//        return authService.register(request);
//    }
//
//    @PostMapping("/refresh/{username}")
//    public LoginResponseDto refresh(@PathVariable String username) {
//        return authService.refreshByUsername(username);
//    }
//
//    @GetMapping("/token/{username}")
//    public AuthModel getToken(@PathVariable String username) {
//        return authService.getTokenByUsername(username);
//    }
//
//    @GetMapping("/access-token/{username}")
//    public String getValidAccessToken(@PathVariable String username) {
//        return authService.getValidAccessToken(username);
//    }
//}
