package vendora.app.variantProperty.util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository 
public interface VariantPropertyRepository extends  JpaRepository<VariantProperty,Long>, JpaSpecificationExecutor<VariantProperty>{
    
}
