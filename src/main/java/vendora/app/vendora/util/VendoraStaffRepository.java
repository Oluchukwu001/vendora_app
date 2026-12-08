package vendora.app.vendora.util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
@Repository 
public interface VendoraStaffRepository extends JpaRepository<VendoraStaff,Long>,JpaSpecificationExecutor<VendoraStaff> {
    boolean existsByPhoneNumber(String phoneNumber);
}
