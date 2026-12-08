package vendora.app.vendora.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.util.ServiceUtil;
import vendora.app.vendora.dtos.StaffResponse;
import vendora.app.vendora.util.VendoraStaffRepository;
@Service 
@RequiredArgsConstructor 
public class GetVendoraStaffById {
    private final VendoraStaffRepository vendoraStaffRepository;
    public StaffResponse execute(Long vendoraStaffId){
        if(vendoraStaffId==null){
            throw new BadRequestException("Vendora staff ID can't be null");
        }
        return StaffResponse.toVendoraStaff(ServiceUtil.findOrThrow(vendoraStaffRepository, vendoraStaffId, "VendoraStaff"));
    }
}
