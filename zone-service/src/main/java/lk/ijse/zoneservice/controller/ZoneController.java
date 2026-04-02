//package lk.ijse.zoneservice.controller;
//
//import jakarta.validation.Valid;
//import lk.ijse.zoneservice.dto.createZoneReqDto;
//import lk.ijse.zoneservice.dto.updateZoneReqDto;
//import lk.ijse.zoneservice.dto.zoneResponseDto;
//import lk.ijse.zoneservice.service.ZoneService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/zones")
//@RequiredArgsConstructor
//public class ZoneController {
//    private final ZoneService zoneService;
//
//    @PostMapping
//    public zoneResponseDto createZone(@Valid @RequestBody createZoneReqDto request) {
//        return zoneService.createZone(request);
//    }
//
//    @GetMapping("/{id}")
//    public zoneResponseDto getZoneById(@PathVariable Long id) {
//        return zoneService.getZoneById(id);
//    }
//
//    @GetMapping
//    public List<zoneResponseDto> getAllZones() {
//        return zoneService.getAllZones();
//    }
//
//    @PutMapping("/{id}")
//    public zoneResponseDto updateZone(@PathVariable Long id, @Valid @RequestBody updateZoneReqDto request) {
//        return zoneService.updateZone(id, request);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteZone(@PathVariable Long id) {
//        zoneService.deleteZone(id);
//        return "Zone deleted successfully";
//    }
//}
