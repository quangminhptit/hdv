//package com.GRPC;
//
//import GRPC.TextBatchAnswer;
//import GRPC.TypedJudgeRequest;
//import GRPC.TypedJudgeResponse;
//import GRPC.TypedJudgeServiceGrpc;
//import GRPC.TypedSubmitRequest;
//import GRPC.TypedSubmitResponse;
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//public class GRPC_Character_pl4Zo1jZ {
//
//  public static void main(String[] args) {
//    String msv = "B22DCCN544";
//    String qCode = "pl4Zo1jZ";
//    String ip = "36.50.135.242";
//    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240).usePlaintext().build();
//    TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
//    TypedJudgeRequest typedJudgeRequest = TypedJudgeRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode).build();
//    TypedJudgeResponse res = stub.requestTyped(typedJudgeRequest);
//    System.out.println(res.getTextBatch());
//    List<String> level = List.of("INFO", "WARN", "ERROR");
//    Map<String, Integer> mp = new HashMap<>();
//    List<String> val = new ArrayList<>();
//    for (String e:res.getTextBatch().getEntriesList()){
//      for(String l:level){
//        if (e.contains(l)){
//          mp.put(l, mp.getOrDefault(l, 0)+1);
//          if ("ERROR".equals(l)){
//
//          }
//        }
//      }
//      String[] a = e.split(" ");
//      for (String tmp:a){
//        if (tmp.contains("code=")){
//          int id = tmp.indexOf("code=");
//          if (id!=-1){
//            if (val.isEmpty()){
//              val.add(tmp.substring(id+5, tmp.length()));
//            }
//          }
//        }
//      }
//    }
//    TextBatchAnswer textBatchAnswer = TextBatchAnswer.newBuilder().putAllCounts(mp).addAllValues(val).build();
//    TypedSubmitRequest typed = TypedSubmitRequest.newBuilder().setRequestId(res.getRequestId())
//        .setQuestionAlias(qCode)
//        .setStudentCode(msv)
//        .setTextBatchAnswer(textBatchAnswer)
//        .build();
//    TypedSubmitResponse response = stub.submitTyped(typed);
//    System.out.println(response.getStatus());
//  }
//
//}
