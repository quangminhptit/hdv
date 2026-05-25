//package com.GRPC;
//
//import GRPC.JudgeRequest;
//import GRPC.JudgeResponse;
//import GRPC.JudgeServiceGrpc;
//import GRPC.SubmitRequest;
//import GRPC.SubmitResponse;
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import java.util.Arrays;
//
//public class GRPC_Character_QpiHiQTK {
//
//  public static void main(String[] args) {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "QpiHiQTK";
//    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240).usePlaintext().build();
//    JudgeServiceGrpc.JudgeServiceBlockingStub stub = JudgeServiceGrpc.newBlockingStub(channel);
//    JudgeRequest judgeRequest = JudgeRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode).build();
//    JudgeResponse judgeResponse = stub.request(judgeRequest);
//    System.out.println(judgeResponse.getData());
//    String[] a = judgeResponse.getData().trim().split(",");
//    Arrays.sort(a);
//    String ans = String.join(",", a);
//    SubmitRequest submitRequest = SubmitRequest.newBuilder()
//        .setStudentCode(msv)
//        .setQuestionAlias(qCode)
//        .setRequestId(judgeResponse.getRequestId())
//        .setAnswer(ans).build();
//    SubmitResponse submitResponse = stub.submit(submitRequest);
//    System.out.println(submitResponse.getStatus());
//  }
//
//}
