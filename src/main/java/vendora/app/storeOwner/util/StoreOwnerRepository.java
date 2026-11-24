package vendora.app.storeOwner.util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
@Repository 
public interface StoreOwnerRepository extends  JpaRepository<StoreOwner,Long>,JpaSpecificationExecutor<StoreOwner>{
    
}
