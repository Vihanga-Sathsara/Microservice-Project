//package lk.ijse.sensortelemetryservice.controller;
//
//import lk.ijse.sensortelemetryservice.model.SensorReadingModel;
//import lk.ijse.sensortelemetryservice.service.SensorService;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/sensors")
//public class SensorController {
//    private final SensorService sensorService;
//
//    public SensorController (SensorService sensorService){
//        this.sensorService = sensorService;
//    }
//
//    @GetMapping("/latest")
//    public SensorReadingModel getLatestReading(){
//        return sensorService.getLatestReading();
//    }
//}
