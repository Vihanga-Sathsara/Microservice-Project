//package lk.ijse.cropservice.controller;
//
//import lk.ijse.cropservice.Service.CropService;
//import lk.ijse.cropservice.dto.CropReqDto;
//import lk.ijse.cropservice.dto.CropStatusUpdateDto;
//import lk.ijse.cropservice.model.CropModel;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/crops")
//@RequiredArgsConstructor
//public class CropController {
//    private final CropService cropService;
//
//    @PostMapping
//    public CropModel createCrop(@RequestBody CropReqDto request) {
//        return cropService.createCrop(request);
//    }
//
//    @PutMapping("/{id}/status")
//    public CropModel updateStatus(@PathVariable Long id, @RequestBody CropStatusUpdateDto request) {
//        return cropService.updateStatus(id, request);
//    }
//
//    @GetMapping
//    public List<CropModel> getAllCrops() {
//        return cropService.getAllCrops();
//    }
//}
