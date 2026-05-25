//package com.GRPC;
//
//import GRPC.SensorReading;
//import GRPC.SensorTelemetryAnswer;
//import GRPC.SensorTelemetryData;
//import GRPC.TypedJudgeRequest;
//import GRPC.TypedJudgeResponse;
//import GRPC.TypedJudgeServiceGrpc;
//import GRPC.TypedSubmitRequest;
//import GRPC.TypedSubmitResponse;
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.Collections;
//import java.util.List;
//
//public class GRPC_Data_pdB7n6Cn {
//
//  public static void main(String[] args) {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "pdB7n6Cn";
//    ManagedChannel managedChannel = ManagedChannelBuilder.forAddress(ip, 2240).usePlaintext().build();
//    TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(managedChannel);
//    TypedJudgeRequest typedJudgeRequest = TypedJudgeRequest.newBuilder().setQuestionAlias(qCode).setStudentCode(msv).build();
//    TypedJudgeResponse response = stub.requestTyped(typedJudgeRequest);
//    System.out.println(response.getRequestId());
//    System.out.println(response.getSensorTelemetry());
//    double avg = 0;
//    double sum = 0;
//    SensorTelemetryData sensor = response.getSensorTelemetry();
//    for (SensorReading sr:sensor.getReadingsList()){
//      sum+=sr.getValue();
//    }
//    avg = sum/ sensor.getReadingsList().size();
//    List<Double> values = new ArrayList<>(
//        sensor.getReadingsList().stream().map(SensorReading::getValue).toList());
//    Collections.sort(values);
//    int index = (int) Math.ceil(sensor.getReadingsList().size()*0.95)-1;
//    double p95 = values.get(index);
//    int cnt = Math.toIntExact(values.stream().filter(v -> v > sensor.getThreshold()).count());
//    SensorTelemetryAnswer answer = SensorTelemetryAnswer.newBuilder().setAnomalyCount(cnt).setAverage(avg).setP95(p95).build();
//    TypedSubmitRequest submitRequest = TypedSubmitRequest.newBuilder().setRequestId(response.getRequestId()).setQuestionAlias(qCode).setStudentCode(msv).setSensorTelemetryAnswer(answer).build();
//    TypedSubmitResponse response1 = stub.submitTyped(submitRequest);
//    System.out.println(response1);
//
//  }
//
//}
