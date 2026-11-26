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

import com.appointment.model.Patient;
@Repository
public class PatientRepository {
    // Gán giá trị JdbcTemplate 1 lần duy nhất
    private final JdbcTemplate jdbcTemplate;
    // Gán vào thuộc tính class
    public PatientRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    // Tạo row mapper 1 lần duy nhất
    private final RowMapper<Patient> mapper = new RowMapper<Patient>(){
        @Override
        public Patient mapRow(ResultSet rs, int rowNum) throws SQLException{
            return new Patient(
                rs.getInt("patient_id"),
                rs.getString("patient_fullname"),
                rs.getDate("patient_date_of_birth").toLocalDate(),
                rs.getString("patient_gender"),
                rs.getString("patient_phone"),
                rs.getString("patient_address")
            );
        }
    };
    // Insert patient
    public int insertPatient(Patient patient){
        String sql = "INSERT INTO patients(patient_fullname, patient_date_of_birth, patient_gender" +
                        ", patient_phone, patient_address) VALUES(?,?,?,?,?);";
        // Lưu id tự sinh ra từ sql
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int result = jdbcTemplate.update(connection -> {
            // Gán giá trị vào câu lệnh sql và trả về id được tạo
            PreparedStatement ps = connection.prepareStatement(
                sql, new String[]{"patient_id"}
            );
            // Gán dữ liệu vào PreparedStatement
            ps.setString(1, patient.getPatientFullname());
            ps.setObject(2, patient.getPatientDateOfBirth());
            ps.setString(3, patient.getPatientGender());
            ps.setString(4, patient.getPatientPhone());
            ps.setString(5, patient.getPatientAddress());
            return ps;
        }, keyHolder);
        if (result > 0) {
            patient.setPatientId(keyHolder.getKey().intValue());
        }
        return result;
    }
    // Select patient
    public List<Patient> selectPatient(){
        String sql = "SELECT * FROM patients";
        return jdbcTemplate.query(sql, mapper);
    }
    // Select patient id
    public Patient selectPatientId(Integer id){
        String sql = "SELECT * FROM patients WHERE patient_id=?;";
        return jdbcTemplate.queryForObject(sql, mapper, id);
    }
    // Update patient
    public Patient updatePatient(Patient patient){
        String sql = "UPDATE patients SET patient_fullname=?, patient_date_of_birth=?," + 
                    " patient_gender=?, patient_phone=?, patient_address=? WHERE patient_id=?";
        int count = jdbcTemplate.update(sql, patient.getPatientFullname(),
            patient.getPatientDateOfBirth(),
            patient.getPatientGender(),
            patient.getPatientPhone(),
            patient.getPatientAddress(),
            patient.getPatientId());
        if (count > 0){
            return selectPatientId(patient.getPatientId());
        }
        return null;
    }
    // Delete patient
    public Integer deletePatient(Integer id){
        String sql = "DELETE FROM patients WHERE patient_id=?";
        return jdbcTemplate.update(sql, id);
    }
}


