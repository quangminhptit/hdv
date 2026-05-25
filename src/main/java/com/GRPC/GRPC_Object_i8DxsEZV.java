//package com.GRPC;
//
//import GRPC.JudgeRequest;
//import GRPC.JudgeResponse;
//import GRPC.JudgeServiceGrpc;
//import GRPC.SubmitRequest;
//import GRPC.SubmitResponse;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//
//class Data{
//  public String name;
//  public double price;
//  public double taxRate;
//  public double discount;
//}
//public class GRPC_Object_i8DxsEZV {
//
//  public static void main(String[] args) throws Exception{
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "i8DxsEZV";
//    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240).usePlaintext().build();
//    JudgeServiceGrpc.JudgeServiceBlockingStub stub = JudgeServiceGrpc.newBlockingStub(channel);
//    JudgeRequest judgeRequest = JudgeRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode).build();
//    JudgeResponse judgeResponse = stub.request(judgeRequest);
//    System.out.println(judgeResponse);
//    ObjectMapper objectMapper = new ObjectMapper();
//    Data data = objectMapper.readValue(judgeResponse.getData(), Data.class);
//    double finalP = data.price*(1+ data.taxRate/100) - data.discount;
//    SubmitRequest submitRequest = SubmitRequest.newBuilder().setRequestId(judgeResponse.getRequestId())
//        .setStudentCode(msv)
//        .setQuestionAlias(qCode)
//        .setAnswer(String.valueOf(finalP)).build();
//    SubmitResponse submitResponse = stub.submit(submitRequest);
//    System.out.println(submitResponse.getStatus());
//  }
//
//}
