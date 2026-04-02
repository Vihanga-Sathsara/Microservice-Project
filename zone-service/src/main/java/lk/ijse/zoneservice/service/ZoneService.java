//package lk.ijse.zoneservice.service;
//
//import lk.ijse.zoneservice.dto.*;
////import lk.ijse.zoneservice.model.ZoneModel;
//import lk.ijse.zoneservice.repository.ZoneRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class ZoneService {
////    private final ZoneRepository zoneRepository;
//    private final WebClient.Builder webClientBuilder;
//
//    @Value("${external.auth.base-url}")
//    private String authBaseUrl;
//
//    @Value("${external.iot.base-url}")
//    private String iotBaseUrl;
//
//    @Value("${iot.username}")
//    private String username;
//
//    public zoneResponseDto createZone(createZoneReqDto request) {
////
////        if (request.getMinTemp() >= request.getMaxTemp()) {
////            throw new RuntimeException("minTemp must be strictly less than maxTemp");
////        }
////
////        String accessToken = webClientBuilder.build()
////                .get()
////                .uri(authBaseUrl + "/access-token/{username}", username)
////                .retrieve()
////                .bodyToMono(String.class)
////                .block();
////
////        if (accessToken == null || accessToken.isBlank()) {
////            throw new RuntimeException("Failed to get valid access token");
////        }
////
////
////        deviceCreateReqDto deviceRequest = new deviceCreateReqDto(
////                request.getZoneName() + "-Sensor",
////                request.getZoneName()
////        );
//
////        deviceResDto deviceResponse = webClientBuilder.build()
////                .post()
////                .uri(iotBaseUrl + "/devices")
////                .header("Authorization", "Bearer " + accessToken)
////                .bodyValue(deviceRequest)
////                .retrieve()
////                .bodyToMono(deviceResDto.class)
////                .block();
////
////        if (deviceResponse == null || deviceResponse.getDeviceId() == null) {
////            throw new RuntimeException("Failed to register device in IoT API");
////        }
//
//
////        ZoneModel zone = new ZoneModel();
////        zone.setZoneName(request.getZoneName());
////        zone.setMinTemp(request.getMinTemp());
////        zone.setMaxTemp(request.getMaxTemp());
////        zone.setDeviceId(deviceResponse.getDeviceId());
////
////        ZoneModel saved = zoneRepository.save(zone);
////
////        return new zoneResponseDto(
////                saved.getId(),
////                saved.getZoneName(),
////                saved.getMinTemp(),
////                saved.getMaxTemp(),
////                saved.getDeviceId()
////        );
////    }
////
////    public zoneResponseDto getZoneById(Long id) {
////        ZoneModel zone = zoneRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Zone not found"));
////
////        return new zoneResponseDto(
////                zone.getId(),
////                zone.getZoneName(),
////                zone.getMinTemp(),
////                zone.getMaxTemp(),
////                zone.getDeviceId()
////        );
////    }
////
////    public List<zoneResponseDto> getAllZones() {
////        return zoneRepository.findAll().stream()
////                .map(zone -> new zoneResponseDto(
////                        zone.getId(),
////                        zone.getZoneName(),
////                        zone.getMinTemp(),
////                        zone.getMaxTemp(),
////                        zone.getDeviceId()
////                ))
////                .toList();
////    }
////
////
////    public zoneResponseDto updateZone(Long id, updateZoneReqDto request) {
////
////        if (request.getMinTemp() >= request.getMaxTemp()) {
////            throw new RuntimeException("minTemp must be strictly less than maxTemp");
////        }
////
////        ZoneModel zone = zoneRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Zone not found"));
////
////        zone.setZoneName(request.getZoneName());
////        zone.setMinTemp(request.getMinTemp());
////        zone.setMaxTemp(request.getMaxTemp());
////
////        ZoneModel updated = zoneRepository.save(zone);
////
////        return new zoneResponseDto(
////                updated.getId(),
////                updated.getZoneName(),
////                updated.getMinTemp(),
////                updated.getMaxTemp(),
////                updated.getDeviceId()
////        );
////    }
////
////    public void deleteZone(Long id) {
////        ZoneModel zone = zoneRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Zone not found"));
////
////        zoneRepository.delete(zone);
////    }
////}