package com.worasittisin.spring001.model.service;

import com.worasittisin.spring001.model.Product;
import com.worasittisin.spring001.model.dto.CreateProductDto;
import com.worasittisin.spring001.model.dto.UpdateProductDto;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product addNewProduct(CreateProductDto createProductDto);
    Product updateProductById(Integer id, UpdateProductDto updateProductDto);
}