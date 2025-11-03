package ru.chamortsev.gate.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.chamortsev.data.api.StudentGateApi;
import ru.chamortsev.data.model.StudentGateCreateRequest;
import ru.chamortsev.data.model.StudentGateResponse;
import ru.chamortsev.gate.client.api.StudentDataApi;
import ru.chamortsev.gate.client.model.StudentDataCreateRequest;
import ru.chamortsev.gate.client.model.StudentDataResponse;

@RestController
@RequiredArgsConstructor
public class StudentGateController implements StudentGateApi {

    private final StudentDataApi studentDataApi;

    @Override
    public ResponseEntity<StudentGateResponse> createStudent(StudentGateCreateRequest request) {
        StudentDataCreateRequest dataRequest = new StudentDataCreateRequest();
        dataRequest.setFullName(request.getFullName());
        dataRequest.setPassport(request.getPassport());
        StudentDataResponse dataResponse = studentDataApi.createStudentDataInData(dataRequest);
        StudentGateResponse gateResponse = new StudentGateResponse();
        gateResponse.setId(dataResponse.getId());
        gateResponse.setFullName(dataResponse.getFullName());
        gateResponse.setPassport(dataResponse.getPassport());
        return ResponseEntity.status(201).body(gateResponse);
    }
}