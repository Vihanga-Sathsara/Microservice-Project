//package lk.ijse.sensortelemetryservice.service;
//
//import lk.ijse.sensortelemetryservice.dto.AutomationReDto;
//import lk.ijse.sensortelemetryservice.dto.SensorReadingDto;
//import lk.ijse.sensortelemetryservice.dto.ZoneRespDto;
//import lk.ijse.sensortelemetryservice.model.SensorReadingModel;
//import lk.ijse.sensortelemetryservice.repository.SensorReadingRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class SensorService {
//    private final SensorReadingRepository sensorReadingRepository;
//    private final WebClient.Builder webClientBuilder;
//
//    @Value("${external.auth.base-url}")
//    private String authBaseUrl;
//
//    @Value("${external.iot.base-url}")
//    private String iotBaseUrl;
//
//    @Value("${external.zone.base-url}")
//    private String zoneBaseUrl;
//
//    @Value("${automation.service.url}")
//    private String automationServiceUrl;
//
//    @Value("${iot.username}")
//    private String username;
//
//    public SensorReadingModel getLatestReading() {
//        return sensorReadingRepository.findTopByOrderByIdDesc();
//    }
//
//    @Scheduled(fixedRate = 10000)
//    public void fetchAndPushTelemetry() {
//        try {
//            System.out.println("FETCHING SENSOR DATA");
//
//            String accessToken = webClientBuilder.build()
//                    .get()
//                    .uri(authBaseUrl + "/access-token/{username}", username)
//                    .retrieve()
//                    .bodyToMono(String.class)
//                    .block();
//
//            if (accessToken == null || accessToken.isBlank()) {
//                throw new RuntimeException("Failed to get valid access token");
//            }
//
//            ZoneRespDto[] zoneArray = webClientBuilder.build()
//                    .get()
//                    .uri(zoneBaseUrl + "/api/zones")
//                    .retrieve()
//                    .bodyToMono(ZoneRespDto[].class)
//                    .block();
//
//            if (zoneArray == null || zoneArray.length == 0) {
//                System.out.println("No zones found.");
//                return;
//            }
//
//            List<ZoneRespDto> zones = Arrays.asList(zoneArray);
//
//            for (ZoneRespDto zone : zones) {
//
//                if (zone.getDeviceId() == null || zone.getDeviceId().isBlank()) {
//                    System.out.println("Skipping zone " + zone.getZoneName() + " - no deviceId");
//                    continue;
//                }
//
//                try {
//                    SensorReadingDto response = webClientBuilder.build()
//                            .get()
//                            .uri(iotBaseUrl + "/devices/telemetry/{deviceId}", zone.getDeviceId())
//                            .header("Authorization", "Bearer " + accessToken)
//                            .retrieve()
//                            .bodyToMono(SensorReadingDto.class)
//                            .block();
//
//                    if (response == null || response.getDeviceId() == null) {
//                        System.out.println("No telemetry for zone: " + zone.getZoneName());
//                        continue;
//                    }
//
//                    SensorReadingModel reading = new SensorReadingModel();
//                    reading.setDeviceId(response.getDeviceId());
//                    reading.setZoneId(response.getZoneId());
//                    reading.setTemperature(response.getTemperature());
//                    reading.setHumidity(response.getHumidity());
//                    reading.setCapturedAt(response.getCapturedAt());
//
//                    SensorReadingModel saved = sensorReadingRepository.save(reading);
//
//
//                    AutomationReDto automationRequest = new AutomationReDto(
//                            saved.getZoneId(),
//                            saved.getDeviceId(),
//                            saved.getTemperature(),
//                            saved.getHumidity(),
//                            saved.getCapturedAt()
//                    );
//
//                    webClientBuilder.build()
//                            .post()
//                            .uri(automationServiceUrl + "/api/automation/process")
//                            .bodyValue(automationRequest)
//                            .retrieve()
//                            .bodyToMono(Void.class)
//                            .block();
//
//                    System.out.println("Telemetry pushed for zone: " + zone.getZoneName());
//
//                } catch (Exception ex) {
//                    System.out.println("Error fetching zone " + zone.getZoneName() + ": " + ex.getMessage());
//                }
//            }
//
//            System.out.println("SENSOR FETCH COMPLETE");
//
//        } catch (Exception e) {
//            System.out.println("Error in fetchAndPushTelemetry(): " + e.getMessage());
//        }
//    }
//
//}
