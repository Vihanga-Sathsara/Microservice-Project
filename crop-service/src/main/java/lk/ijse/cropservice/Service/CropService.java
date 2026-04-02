//package lk.ijse.cropservice.Service;
//
//import lk.ijse.cropservice.dto.CropReqDto;
//import lk.ijse.cropservice.dto.CropStatusUpdateDto;
//import lk.ijse.cropservice.enums.CropStatus;
//import lk.ijse.cropservice.model.CropModel;
//import lk.ijse.cropservice.repository.CropRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class CropService {
//
//    private final CropRepository cropRepository;
//
//    public CropModel createCrop(CropReqDto request) {
//        CropModel crop = new CropModel();
//        crop.setCropName(request.getCropName());
//        crop.setQuantity(request.getQuantity());
//        crop.setZoneName(request.getZoneName());
//        crop.setStatus(CropStatus.SEEDLING); // default state
//
//        return cropRepository.save(crop);
//    }
//
//    public CropModel updateStatus(Long id, CropStatusUpdateDto request) {
//        CropModel crop = cropRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Crop not found"));
//
//        crop.setStatus(request.getStatus());
//        return cropRepository.save(crop);
//    }
//
//    public List<CropModel> getAllCrops() {
//        return cropRepository.findAll();
//    }
//}
