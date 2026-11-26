package com.appointment.repository;

import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.appointment.model.Appointment;
@Repository
public class AppointmentRepository {
    // Gán giá trị JdbcTemplate 1 lần duy nhất
    private final JdbcTemplate jdbcTemplate;
    // Gán vào thuộc tính class
    public AppointmentRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    // Tạo row mapper 1 lần duy nhất
    private final RowMapper<Appointment> mapper = new RowMapper<Appointment>(){
        @Override
        public Appointment mapRow(ResultSet rs, int rowNum) throws SQLException{
            return new Appointment(
                rs.getInt("appointment_id"),
                rs.getInt("patient_id"),
                rs.getInt("doctor_id"),
                rs.getTimestamp("appointment_datetime").toLocalDateTime(),
                rs.getString("appointment_reason"),
                rs.getString("appointment_status"),
                rs.getTimestamp("appointment_created_at").toLocalDateTime()
            );
        }
    };
    // Insert Appointment
    public int insertAppointment(Appointment appointment){
        String sql = "INSERT INTO appointments(patient_id, doctor_id, appointment_datetime, appointment_reason" +
                        ", appointment_status) VALUES(?,?,?,?,?);";
        // Lưu id tự sinh ra từ sql
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int result = jdbcTemplate.update(connection -> {
            // Gán giá trị vào câu lệnh sql và trả về id được tạo
            PreparedStatement ps = connection.prepareStatement(
                sql, new String[]{"appointment_id"}
            );
            // Gán dữ liệu vào PreparedStatement
            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setTimestamp(3, Timestamp.valueOf(appointment.getAppointmentDatetime()));
            ps.setString(4, appointment.getAppointmentReason());
            ps.setString(5, appointment.getAppointmentStatus());
            return ps;
        }, keyHolder);
        if (result > 0) {
            appointment.setAppointmentId(keyHolder.getKey().intValue());
        }
        return result;
    }
    // Select Appointment
    public List<Appointment> selectAppointment(){
        String sql = "SELECT * FROM appointments";
        return jdbcTemplate.query(sql, mapper);
    }
    // Select Appointment id
    public Appointment selectAppointmentId(Integer id){
        String sql = "SELECT * FROM appointments WHERE appointment_id=?;";
        return jdbcTemplate.queryForObject(sql, mapper, id);
    }
    // Update Appointment
    public Appointment updateAppointment(Appointment appointment){
        String sql = "UPDATE appointments SET patient_id=?, doctor_id=?, appointment_datetime=?, appointment_reason=?," +
            " appointment_status=? WHERE appointment_id=?";
        int count = jdbcTemplate.update(sql, appointment.getPatientId(),
            appointment.getDoctorId(),
            Timestamp.valueOf(appointment.getAppointmentDatetime()),
            appointment.getAppointmentReason(),
            appointment.getAppointmentStatus(),
            appointment.getAppointmentId());
        if (count > 0){
            return selectAppointmentId(appointment.getAppointmentId());
        }
        return null;
    }
    // Delete Appointment
    public Integer deleteAppointment(Integer id){
        String sql = "DELETE FROM appointments WHERE appointment_id=?";
        return jdbcTemplate.update(sql, id);
    }
}