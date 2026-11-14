// package vendora.app.util;

// import org.springframework.stereotype.Component;

// import vendora.app.exception.BadRequestException;



// @Component
// public class EntityResolver {
//     private final ProductRepo productRepo;

//     public EntityResolver(ProductRepo productRepo) {
//         this.productRepo = productRepo;
//     }

//     public Product resolveProduct(Long id){
//         if(id == null) throw new BadRequestException("Produdct ID is required");
//         return productRepo.findById(id).orElseThrow(() -> new BadRequestException("Product not found"));
//     }

// }
