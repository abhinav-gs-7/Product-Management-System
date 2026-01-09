package Abhinav.projectmanagementsystem.service;


import Abhinav.projectmanagementsystem.entity.Product;
import Abhinav.projectmanagementsystem.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
@Autowired
    private ProductRepository productRepository;

public Product createProduct(Product product){
    return productRepository.save(product);
}
    public Product getProductByid(Long id){
        return productRepository.findById(id).orElseThrow(()->new RuntimeException("Product Not Found"));
    }
    public List<Product> getProducts(){
        return productRepository.findAll();
    }
    public void  deleteProductByid(Long id){

        productRepository.delete(getProductByid(id));
    }
    public void  deleteProduct(Product product){

        productRepository.delete(product);
    }
    public Page<Product> getAlllByPage(int page,int size){
     Pageable pageable = PageRequest.of(page, size);
     return productRepository.findAll(pageable);
    }
    public Product updateProduct(Product product){
        return productRepository.save(product);
    }
}
