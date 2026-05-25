//package com.GRPC;
//
//import GRPC.CarrierQuote;
//import GRPC.ShippingQuoteAnswer;
//import GRPC.ShippingQuoteData;
//import GRPC.SubmitRequest;
//import GRPC.TypedJudgeRequest;
//import GRPC.TypedJudgeResponse;
//import GRPC.TypedJudgeServiceGrpc;
//import GRPC.TypedSubmitRequest;
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import java.util.Comparator;
//
//public class GRPC_Object_TQlxC1FG {
//
//  public static void main(String[] args) {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "TQlxC1FG";
//    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240)
//        .usePlaintext().build();
//    TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
//    TypedJudgeRequest typedJudgeRequest = TypedJudgeRequest.newBuilder().setStudentCode(msv).setQuestionAlias(qCode)
//        .build();
//    TypedJudgeResponse typedJudgeResponse = stub.requestTyped(typedJudgeRequest);
//    ShippingQuoteData s = typedJudgeResponse.getShippingQuote();
//    CarrierQuote data = typedJudgeResponse.getShippingQuote().getQuotesList()
//        .stream()
//        .filter(v -> v.getEtaDays() <= s.getMaxEtaDays())
//        .min(Comparator.comparingDouble((CarrierQuote v) -> (v.getBaseFee() + s.getWeightKg() * v.getPerKgFee()))
//            .thenComparing(Comparator.comparingDouble(CarrierQuote::getReliability).reversed()))
//        .get();
//    ShippingQuoteAnswer shippingQuoteAnswer = ShippingQuoteAnswer.newBuilder().setCarrier(data.getCarrier())
//        .setTotalFee(data.getBaseFee() + typedJudgeResponse.getShippingQuote().getWeightKg() * data.getPerKgFee())
//        .setEtaDays(data.getEtaDays()).build();
//    TypedSubmitRequest submitRequest = TypedSubmitRequest.newBuilder().setRequestId(typedJudgeResponse.getRequestId())
//        .setStudentCode(msv)
//        .setQuestionAlias(qCode)
//        .setShippingQuoteAnswer(shippingQuoteAnswer)
//        .build();
//    stub.submitTyped(submitRequest);
//
//
//  }
//
//}
