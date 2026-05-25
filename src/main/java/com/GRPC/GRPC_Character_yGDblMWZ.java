//package com.GRPC;
//
//import GRPC.SubmitRequest;
//import GRPC.TextBatchAnswer;
//import GRPC.TypedJudgeRequest;
//import GRPC.TypedJudgeResponse;
//import GRPC.TypedJudgeServiceGrpc;
//import GRPC.TypedSubmitRequest;
//import GRPC.TypedSubmitResponse;
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Map;
//import java.util.Set;
//
//public class GRPC_Character_yGDblMWZ {
//
//  public static void main(String[] args) {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "yGDblMWZ";
//    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240).usePlaintext().build();
//    TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
//    TypedJudgeRequest typedJudgeRequest = TypedJudgeRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode).build();
//    TypedJudgeResponse res = stub.requestTyped(typedJudgeRequest);
//    System.out.println(res.getTextBatch());
//    Map<String, Integer> count = new HashMap<>();
//    Set<String> s = new HashSet<>();
//    List<String> key = List.of("account", "payment", "refund", "shipping");
//    for (String e:res.getTextBatch().getEntriesList()){
//      for (String k:key){
//        if (e.toLowerCase().contains(k)){
//          count.put(k, count.getOrDefault(k, 0)+1);
//          s.add(k);
//        }
//      }
//    }
//    List<String> ansL = new ArrayList<>(s);
//    Collections.sort(ansL);
//    TextBatchAnswer textBatchAnswer = TextBatchAnswer.newBuilder().putAllCounts(count).addAllValues(ansL).build();
//    TypedSubmitRequest submitRequest = TypedSubmitRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode)
//        .setRequestId(res.getRequestId())
//        .setTextBatchAnswer(textBatchAnswer)
//        .build();
//    TypedSubmitResponse submitResponse = stub.submitTyped(submitRequest);
//    System.out.println(submitResponse.getStatus());
//
//
//  }
//
//}
