
package com.example.product.controller;

import com.example.product.model.Product;
import com.example.product.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

 @Autowired
 private ProductService service;

 @PostMapping
 public Product addProduct(@RequestBody Product product){
  return service.addProduct(product);
 }

 @GetMapping("/category/{category}")
 public List<Product> byCategory(@PathVariable String category){
  return service.getByCategory(category);
 }

 @GetMapping("/filter")
 public List<Product> filter(@RequestParam double min,@RequestParam double max){
  return service.filterPrice(min,max);
 }

 @GetMapping("/sorted")
 public List<Product> sorted(){
  return service.sortedProducts();
 }

 @GetMapping("/expensive/{price}")
 public List<Product> expensive(@PathVariable double price){
  return service.expensive(price);
 }
}
