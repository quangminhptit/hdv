package com.GRPC;

import GRPC.EnrollmentAnswer;
import GRPC.EnrollmentData;
import GRPC.TypedJudgeRequest;
import GRPC.TypedJudgeResponse;
import GRPC.TypedJudgeServiceGrpc;
import GRPC.TypedSubmitRequest;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import java.util.ArrayList;
import java.util.List;

public class GRPC_Object_qnnNBkce {

  public static void main(String[] args) {
    String msv = "B22DCCN544";
    String ip = "36.50.135.242";
    String qCode = "qnnNBkce";
    ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, 2240).usePlaintext().build();
    TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
    TypedJudgeRequest req = TypedJudgeRequest.newBuilder().setQuestionAlias(qCode).setStudentCode(msv).build();
    TypedJudgeResponse res = stub.requestTyped(req);
    System.out.println(res.getRequestId());
    EnrollmentData dt = res.getEnrollment();
    List<String> mc = dt.getRequiredCoursesList().stream().filter(v -> !dt.getCompletedCoursesList().contains(v)).toList();
    double gap = Math.max(0, dt.getMinGpa() - dt.getGpa());
    EnrollmentAnswer ans = EnrollmentAnswer.newBuilder().setEligible(gap == 0 && mc.isEmpty()).setGpaGap(gap).addAllMissingCourses(mc).build();
    TypedSubmitRequest typedSubmitRequest = TypedSubmitRequest.newBuilder().setRequestId(res.getRequestId())
        .setStudentCode(msv)
        .setQuestionAlias(qCode)
        .setEnrollmentAnswer(ans).build();
    stub.submitTyped(typedSubmitRequest);


  }

}
