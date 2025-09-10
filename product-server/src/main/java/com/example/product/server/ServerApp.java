package com.example.product.server;


import io.grpc.Server;
import io.grpc.ServerBuilder;

public class ServerApp {
  public static void main(String[] args) throws Exception {
    Server server = ServerBuilder.forPort(9090)
        .addService(new ProductServiceImpl())
        .build();

    server.start();
    System.out.println("ProductService started on port 9090");
    server.awaitTermination();
  }
}