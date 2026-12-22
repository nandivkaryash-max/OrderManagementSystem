package com.velocity.oms.service;
import com.velocity.oms.domain.Product;import com.velocity.oms.dto.ApiDtos.*;import com.velocity.oms.repository.ProductRepository;
import org.springframework.data.domain.*;import org.springframework.data.jpa.domain.Specification;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service
public class ProductService {
 private final ProductRepository repo;public ProductService(ProductRepository r){repo=r;}
 public Page<ProductResponse> list(String search,String category,Pageable page){Specification<Product> s=(root,q,cb)->cb.isTrue(root.get("active"));if(search!=null&&!search.isBlank())s=s.and((r,q,cb)->cb.or(cb.like(cb.lower(r.get("name")),"%"+search.toLowerCase()+"%"),cb.like(cb.lower(r.get("sku")),"%"+search.toLowerCase()+"%")));if(category!=null&&!category.isBlank())s=s.and((r,q,cb)->cb.equal(cb.lower(r.get("category")),category.toLowerCase()));return repo.findAll(s,page).map(this::dto);}
 public ProductResponse get(Long id){return dto(repo.findById(id).orElseThrow(()->new IllegalArgumentException("Product not found")));}
 @Transactional public ProductResponse create(ProductRequest r){return dto(repo.save(new Product(r.name(),r.sku(),r.description(),r.category(),r.price(),r.stockQuantity())));}
 @Transactional public ProductResponse update(Long id,ProductRequest r){Product p=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Product not found"));p.update(r.name(),r.description(),r.category(),r.price(),r.stockQuantity(),r.active());return dto(p);}
 @Transactional public void delete(Long id){Product p=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Product not found"));p.update(p.getName(),p.getDescription(),p.getCategory(),p.getPrice(),p.getStockQuantity(),false);}
 public ProductResponse dto(Product p){return new ProductResponse(p.getId(),p.getName(),p.getSku(),p.getDescription(),p.getCategory(),p.getPrice(),p.getStockQuantity(),p.isActive());}
}
