package Abhinav.projectmanagementsystem.controller;

import Abhinav.projectmanagementsystem.entity.Product;
import Abhinav.projectmanagementsystem.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@Slf4j
public class Controller {
@Autowired
    private ProductService productService;
  @PostMapping("/create")
  public ResponseEntity<Product> Create(  @RequestBody Product product){

      Product SavedProduct=productService.createProduct(product);
      return new ResponseEntity<>(SavedProduct, HttpStatus.CREATED);

  }
    @GetMapping("/{id}")// give only varIable
    public ResponseEntity<Product> getProduct(@PathVariable Long id){
        return new ResponseEntity<>(productService.getProductByid(id),HttpStatus.OK);
    }
    @GetMapping("/test")
    public String test() {
        return "API WORKING";
    }
    @GetMapping("/all")
    ResponseEntity<List<Product>> getProducts(){
        return new ResponseEntity<List<Product>>(productService.getProducts(),HttpStatus.OK);
    }
    @DeleteMapping("{id}")
    void deleteProductByid(@PathVariable long id){
        productService.deleteProductByid(id);
    }
    @GetMapping("/page")
    ResponseEntity<Page<Product>> getAllByPage(@RequestParam int page,@RequestParam int size){
      return new ResponseEntity<>(productService.getAlllByPage(page,size),HttpStatus.OK);
    }
    @PutMapping("/put")
    ResponseEntity<Product> putProduct( @RequestBody Product product){
        return new ResponseEntity<>(productService.updateProduct(product),HttpStatus.OK);
    }
}
