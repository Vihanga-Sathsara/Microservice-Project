//package lk.ijse.automationservice.service;
//
//import lk.ijse.automationservice.dto.AutomationReqDto;
//import lk.ijse.automationservice.dto.ZoneRespDto;
//import lk.ijse.automationservice.model.AutomationModel;
//import lk.ijse.automationservice.repository.AutomationRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class AutomationService {
//    private final AutomationRepository automationLogRepository;
//    private final WebClient.Builder webClientBuilder;
//
//    @Value("${external.zone.base-url}")
//    private String zoneBaseUrl;
//
//    public String processSensorData(AutomationReqDto request) {
//
//        ZoneRespDto[] zones = webClientBuilder.build()
//                .get()
//                .uri(zoneBaseUrl + "/api/zones")
//                .retrieve()
//                .bodyToMono(ZoneRespDto[].class)
//                .block();
//
//        if (zones == null || zones.length == 0) {
//            throw new RuntimeException("No zones found from Zone Service");
//        }
//
//        ZoneRespDto matchedZone = null;
//        for (ZoneRespDto zone : zones) {
//            if (zone.getDeviceId() != null && zone.getDeviceId().equals(request.getDeviceId())) {
//                matchedZone = zone;
//                break;
//            }
//        }
//
//        if (matchedZone == null) {
//            throw new RuntimeException("Matching zone not found for deviceId: " + request.getDeviceId());
//        }
//
//        String action = "NO_ACTION";
//
//
//        if (request.getTemperature() > matchedZone.getMaxTemp()) {
//            action = "TURN_FAN_ON";
//        } else if (request.getTemperature() < matchedZone.getMinTemp()) {
//            action = "TURN_HEATER_ON";
//        }
//
//        AutomationModel log = new AutomationModel();
//        log.setZoneId(request.getZoneId());
//        log.setDeviceId(request.getDeviceId());
//        log.setTemperature(request.getTemperature());
//        log.setHumidity(request.getHumidity());
//        log.setActionTaken(action);
//        log.setCapturedAt(request.getCapturedAt());
//
//        automationLogRepository.save(log);
//
//        return action;
//    }
//
//    public List<AutomationModel> getAllLogs() {
//        return automationLogRepository.findAll();
//    }
//}
