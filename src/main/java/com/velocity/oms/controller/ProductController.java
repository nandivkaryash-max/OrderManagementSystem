package com.velocity.oms.controller;
import com.velocity.oms.dto.ApiDtos.*;import com.velocity.oms.service.ProductService;import jakarta.validation.Valid;import org.springframework.data.domain.*;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/products")
public class ProductController {private final ProductService service;public ProductController(ProductService s){service=s;}
 @GetMapping public Page<ProductResponse> list(@RequestParam(required=false)String search,@RequestParam(required=false)String category,@PageableDefault(size=12,sort="id",direction=Sort.Direction.DESC)Pageable page){return service.list(search,category,page);}
 @GetMapping("/{id}") public ProductResponse get(@PathVariable Long id){return service.get(id);}
 @PostMapping public ProductResponse create(@Valid @RequestBody ProductRequest r){return service.create(r);}
 @PutMapping("/{id}") public ProductResponse update(@PathVariable Long id,@Valid @RequestBody ProductRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
