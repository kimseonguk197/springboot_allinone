package com.beyond.basic.p2_db.controller;

import com.beyond.basic.p2_db.domain.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/member")
public class MemberJdbcController {

    @Autowired
    private DataSource dataSource;

    @PostMapping("/create")
    public String save(@RequestBody Member member){
        try {
//            데이터베이스 연동 작업
            Connection connection = dataSource.getConnection();
            String sql = "insert into member(name, email, created_time) values(?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, member.getName());
            ps.setString(2, member.getEmail());
            ps.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
//            excuteUpdate : 추가/수정, excuteQuery:조회
            ps.executeUpdate();
            System.out.println("db 저장 완료");
        } catch (SQLException e) {
            System.out.println("db 저장 실패");
            throw new RuntimeException(e);
        }
        return "ok";
    }

    @GetMapping("/info")
    public Member findByEmail(@RequestParam(value = "email") String inputEmail){
        Member member = null;
        try {
            Connection connection = dataSource.getConnection();
            String sql = "select * from member where email = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, inputEmail);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                String name = rs.getString("name");
                String email = rs.getString("email");
                LocalDateTime createdTime = rs.getTimestamp("created_time").toLocalDateTime();
                member = new Member(name, email, createdTime);
//                member = Member.builder().name(name).email(email).created_Time(createdTime).build();
                System.out.println("db 조회 완료");
            }
        } catch (SQLException e) {
            System.out.println("db 조회 실패");
            throw new RuntimeException(e);
        }
        return member;
    }
}
