package com.example.product.server;

import com.example.product.proto.service.ProductServiceGrpc;
import com.example.product.proto.service.GetProductRequest;
import com.example.product.proto.service.GetProductResponse;
import com.example.product.proto.service.CreateProductRequest;
import com.example.product.proto.service.CreateProductResponse;
import com.example.product.proto.service.ListProductsRequest;
import com.example.product.proto.service.ListProductsResponse;
import com.example.product.proto.data.Product;

import io.grpc.stub.StreamObserver;

import java.util.*;

public class ProductServiceImpl extends ProductServiceGrpc.ProductServiceImplBase {

  private final Map<String, Product> productMap = new HashMap<>();

  @Override
  public void getProduct(GetProductRequest request, StreamObserver<GetProductResponse> responseObserver) {
    Product product = productMap.getOrDefault(request.getId(), Product.newBuilder().setId("N/A").setName("Not Found").build());
    GetProductResponse response = GetProductResponse.newBuilder().setProduct(product).build();
    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }

  @Override
  public void createProduct(CreateProductRequest request, StreamObserver<CreateProductResponse> responseObserver) {
    Product product = request.getProduct();
    productMap.put(product.getId(), product);
    responseObserver.onNext(CreateProductResponse.newBuilder().setSuccess(true).build());
    responseObserver.onCompleted();
  }

  @Override
  public void listProducts(ListProductsRequest request, StreamObserver<ListProductsResponse> responseObserver) {
    ListProductsResponse.Builder builder = ListProductsResponse.newBuilder();
    for (Product p : productMap.values()) {
      builder.addProducts(p);
    }
    responseObserver.onNext(builder.build());
    responseObserver.onCompleted();
  }
}