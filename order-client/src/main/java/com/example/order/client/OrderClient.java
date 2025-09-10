package com.example.order.client;

import com.example.product.proto.service.ProductServiceGrpc;
import com.example.product.proto.service.GetProductRequest;
import com.example.product.proto.service.CreateProductRequest;
import com.example.product.proto.data.Product;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class OrderClient {
  public static void main(String[] args) {
    ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090)
        .usePlaintext()
        .build();

    ProductServiceGrpc.ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);

    // Create product
    Product product = Product.newBuilder().setId("101").setName("Laptop").setPrice(59999).build();
    stub.createProduct(CreateProductRequest.newBuilder().setProduct(product).build());

    // Get product
    var response = stub.getProduct(GetProductRequest.newBuilder().setId("101").build());
    System.out.println("Fetched Product: " + response.getProduct());

    channel.shutdown();
  }
}