package com.example.socar_v1.service;

import com.example.socar_v1.entity.User;
import com.example.socar_v1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    @Autowired
    private UserRepository userRepository;

    /**
     * [기존 로직] 상세 분석 리포트 데이터 생성
     */
    public Map<String, Object> analyzeCarDamage(List<String> images) {
        Map<String, Object> result = new HashMap<>();

        // DB 연결 테스트용 (첫 번째 유저 이름 가져오기)
        List<User> userList = (List<User>) userRepository.findAll();
        String dbUserName = userList.isEmpty() ? "익명 유저" : userList.get(0).getUsername();

        // 차량 정보
        Map<String, Object> vehicle = new HashMap<>();
        vehicle.put("modelName", "현대 올 뉴 투싼");
        vehicle.put("year", "2019년식");
        vehicle.put("fuel", "가솔린");
        vehicle.put("mileage", "28,427km");
        vehicle.put("number", "123가 4567");
        vehicle.put("ownerName", dbUserName);
        result.put("vehicle", vehicle);

        // 파손 내역 (가짜 데이터)
        List<Map<String, Object>> damageList = new ArrayList<>();
        Map<String, Object> d1 = new HashMap<>();
        d1.put("part", "운전석 도어");
        d1.put("type", "깊은 스크래치");
        d1.put("severity", 2);
        d1.put("loss", "-20,000");
        d1.put("status", "warning");
        damageList.add(d1);

        result.put("damage", damageList);
        result.put("basePrice", 19700000);
        result.put("damageGrade", 6);
        result.put("gradeStatus", "상위 60% 평균 상태");
        result.put("gradeMessage", "AI 분석 결과 통계적 B- 등급입니다.");

        return result;
    }

    /**
     * [신규 로직] 메인 화면용 히스토리 목록 조회 (페이지네이션 적용)
     * @param page 현재 페이지 번호 (0부터 시작)
     * @param size 한 페이지에 보여줄 데이터 개수
     */
    public Map<String, Object> getUserHistory(int page, int size) {
        // ID 기준으로 내림차순(최신순) 정렬해서 페이지 정보를 만듦
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        // DB에서 해당 페이지의 데이터만 긁어옴
        Page<User> userPage = userRepository.findAll(pageable);

        Map<String, Object> response = new HashMap<>();
        response.put("historyList", userPage.getContent());     // 실제 데이터 목록
        response.put("currentPage", userPage.getNumber());      // 현재 페이지 번호
        response.put("totalItems", userPage.getTotalElements()); // 전체 데이터 개수
        response.put("totalPages", userPage.getTotalPages());   // 전체 페이지 수

        return response;
    }
}