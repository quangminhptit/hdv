//package com.GRPC;
//
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import GRPC.JudgeRequest;
//import GRPC.JudgeResponse;
//import GRPC.JudgeServiceGrpc;
//import GRPC.SubmitRequest;
//import GRPC.SubmitResponse;
//
//public class GRPC_Data_245jjxNE {
//  public static void main(String[] args) {
//    String msv = "B22DCCN544";
//    String qCode = "245jjxNE";
//    String ip = "36.50.135.242";
//    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240)
//        .usePlaintext()
//        .build();
//
//    JudgeServiceGrpc.JudgeServiceBlockingStub stub = JudgeServiceGrpc.newBlockingStub(channel);
//    JudgeRequest request = JudgeRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode).build();
//    JudgeResponse response = stub.request(request);
//    System.out.println("request_id: " + response.getRequestId());
//    System.out.println("data: " + response.getData());
//    String res = response.getData();
//    String[] a = res.split(",");
//    int tong = 0;
//    for (String x:a){
//      tong += Integer.parseInt(x.trim());
//    }
//    SubmitRequest submitRequest = SubmitRequest.newBuilder().setStudentCode(msv).setRequestId(
//        response.getRequestId()).setQuestionAlias(qCode).setAnswer(String.valueOf(tong)).build();
//    SubmitResponse submitResponse = stub.submit(submitRequest);
//    System.out.println("status: " + submitResponse.getStatus());
//    System.out.println("message: " + submitResponse.getMessage());
//
//    channel.shutdown();
//  }
//
//}
