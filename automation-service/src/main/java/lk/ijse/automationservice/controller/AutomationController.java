//package lk.ijse.automationservice.controller;
//
//import lk.ijse.automationservice.dto.AutomationReqDto;
//import lk.ijse.automationservice.model.AutomationModel;
//import lk.ijse.automationservice.service.AutomationService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/automation")
//@RequiredArgsConstructor
//public class AutomationController {
//    private final AutomationService automationService;
//
//    @PostMapping("/process")
//    public String processSensorData(@RequestBody AutomationReqDto request) {
//        return automationService.processSensorData(request);
//    }
//
//    @GetMapping("/logs")
//    public List<AutomationModel> getAllLogs() {
//        return automationService.getAllLogs();
//    }
//}
