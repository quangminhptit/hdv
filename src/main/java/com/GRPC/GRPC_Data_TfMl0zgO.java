//package com.GRPC;
//
//import GRPC.JudgeRequest;
//import GRPC.JudgeResponse;
//import GRPC.JudgeServiceGrpc;
//import GRPC.SubmitRequest;
//import GRPC.SubmitResponse;
//import GRPC.TransactionRecord;
//import GRPC.TransactionRiskAnswer;
//import GRPC.TransactionRiskBatchData;
//import GRPC.TypedJudgeRequest;
//import GRPC.TypedJudgeResponse;
//import GRPC.TypedJudgeServiceGrpc;
//import GRPC.TypedSubmitRequest;
//import GRPC.TypedSubmitResponse;
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import java.util.ArrayList;
//import java.util.List;
//
//public class GRPC_Data_TfMl0zgO {
//
//  public static void main(String[] args) throws Exception{
//    String msv = "B22DCCN544";
//    String qCode = "TfMl0zgO";
//    String ip = "36.50.135.242";
//    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240).usePlaintext().build();
//    TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
//    TypedJudgeRequest judgeRequest = TypedJudgeRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode).build();
//    TypedJudgeResponse judgeResponse = stub.requestTyped(judgeRequest);
//    System.out.println("request_id: " + judgeResponse.getRequestId());
//    System.out.println("data: " + judgeResponse.getTransactionRiskBatch());
//    TransactionRiskBatchData res = judgeResponse.getTransactionRiskBatch();
//    double totalHighRiskAmount = 0;
//    int cnt = 0;
//    List<String> highRiskIds = new ArrayList<>();
//    for (TransactionRecord a:res.getTransactionsList()){
//      boolean isHighRisk = a.getAmount()>=5000 || a.getChargebackCount()>=2 || (a.getNewDevice() && !a.getCountry().equals("VN"));
//      if (isHighRisk) {
//        highRiskIds.add(a.getTransactionId());
//        totalHighRiskAmount += a.getAmount();
//        cnt++;
//      }
//    }
//
//    TransactionRiskAnswer ans = TransactionRiskAnswer.newBuilder()
//        .addAllHighRiskTransactionIds(highRiskIds)
//        .setReviewCount(cnt)
//        .setTotalHighRiskAmount(totalHighRiskAmount)
//        .build();
//
//    TypedSubmitRequest typedSubmitRequest = TypedSubmitRequest.newBuilder().setRequestId(judgeResponse.getRequestId())
//        .setQuestionAlias(qCode).setStudentCode(msv).setTransactionRiskAnswer(ans).build();
//
//    TypedSubmitResponse submitResponse = stub.submitTyped(typedSubmitRequest);
//    System.out.println(submitResponse.getStatus());
//    System.out.println(submitResponse.getMessage());
//    channel.shutdown();
//  }
//
//}
