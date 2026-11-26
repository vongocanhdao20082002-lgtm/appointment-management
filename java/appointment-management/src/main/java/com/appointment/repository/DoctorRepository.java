package com.appointment.repository;

import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.appointment.model.Doctor;
@Repository
public class DoctorRepository {
    // Gán giá trị JdbcTemplate 1 lần duy nhất
    private final JdbcTemplate jdbcTemplate;
    // Gán vào thuộc tính class
    public DoctorRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    // Tạo row mapper 1 lần duy nhất
    private final RowMapper<Doctor> mapper = new RowMapper<Doctor>(){
        @Override
        public Doctor mapRow(ResultSet rs, int rowNum) throws SQLException{
            return new Doctor(
                rs.getInt("doctor_id"),
                rs.getString("doctor_fullname"),
                rs.getDate("doctor_date_of_birth").toLocalDate(),
                rs.getString("doctor_gender"),
                rs.getString("doctor_phone"),
                rs.getString("doctor_address"),
                rs.getString("doctor_specialty")
            );
        }
    };
    // Insert Doctor
    public int insertDoctor(Doctor doctor){
        String sql = "INSERT INTO doctors(doctor_fullname, doctor_date_of_birth, doctor_gender" +
                        ", doctor_phone, doctor_address, doctor_specialty) VALUES(?,?,?,?,?,?);";
        // Lưu id tự sinh ra từ sql
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int result = jdbcTemplate.update(connection -> {
            // Gán giá trị vào câu lệnh sql và trả về id được tạo
            PreparedStatement ps = connection.prepareStatement(
                sql, new String[]{"doctor_id"}
            );
            // Gán dữ liệu vào PreparedStatement
            ps.setString(1, doctor.getDoctorFullname());
            ps.setObject(2, doctor.getDoctorDateOfBirth());
            ps.setString(3, doctor.getDoctorGender());
            ps.setString(4, doctor.getDoctorPhone());
            ps.setString(5, doctor.getDoctorAddress());
            ps.setString(6, doctor.getDoctorSpecialty());
            return ps;
        }, keyHolder);
        if (result > 0) {
            doctor.setDoctorId(keyHolder.getKey().intValue());
        }
        return result;
    }
    // Select Doctor
    public List<Doctor> selectDoctor(){
        String sql = "SELECT * FROM doctors";
        return jdbcTemplate.query(sql, mapper);
    }
    // Select Doctor id
    public Doctor selectDoctorId(Integer id){
        String sql = "SELECT * FROM doctors WHERE doctor_id=?;";
        return jdbcTemplate.queryForObject(sql, mapper, id);
    }
    // Update Doctor
    public Doctor updateDoctor(Doctor doctor){
        String sql = "UPDATE doctors SET doctor_fullname=?, doctor_date_of_birth=?," + 
                    " doctor_gender=?, doctor_phone=?, doctor_address=?, doctor_specialty=? WHERE doctor_id=?";
        int count = jdbcTemplate.update(sql, doctor.getDoctorFullname(),
            doctor.getDoctorDateOfBirth(),
            doctor.getDoctorGender(),
            doctor.getDoctorPhone(),
            doctor.getDoctorAddress(),
            doctor.getDoctorSpecialty(),
            doctor.getDoctorId());
        if (count > 0){
            return selectDoctorId(doctor.getDoctorId());
        }
        return null;
    }
    // Delete Doctor
    public Integer deleteDoctor(Integer id){
        String sql = "DELETE FROM doctors WHERE doctor_id=?";
        return jdbcTemplate.update(sql, id);
    }
}