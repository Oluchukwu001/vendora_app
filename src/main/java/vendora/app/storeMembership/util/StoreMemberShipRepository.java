package vendora.app.storeMembership.util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
@Repository 
public interface StoreMemberShipRepository extends JpaRepository<StoreMembership,Long>, JpaSpecificationExecutor<StoreMembership>{
    
}
