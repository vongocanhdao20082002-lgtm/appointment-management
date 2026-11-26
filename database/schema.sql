-- Tạo database appointment_management
CREATE DATABASE appointment_management
-- Hỗ trợ lưu tiếng Việt
CHARACTER SET utf8mb4
-- So sánh và sắp xếp ký tự không phân biệt hoa thường
COLLATE utf8mb4_unicode_ci;
-- Sử dụng database appointment_management
USE appointment_management;
-- Tạo bảng patients
CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_fullname VARCHAR(100) NOT NULL,
    patient_date_of_birth DATE NOT NULL,
    patient_gender VARCHAR(10) NOT NULL,
    patient_phone VARCHAR(15) NOT NULL,
    patient_address VARCHAR(255),
	-- Check gender
    CONSTRAINT chk_patient_gender
    CHECK (patient_gender IN ('MALE', 'FEMALE', 'OTHER')),
    -- Check phone
    CONSTRAINT check_patient_phone
    CHECK (patient_phone REGEXP '^([0-9]{9}|0[0-9]{9}|\\+84[0-9]{9}|\\+84 [0-9]{9}|\\(\\+84\\)[0-9]{9}|\\(\\+84\\) [0-9]{9})$'),
    -- Tạo chỉ mục không trùng lặp cho phone
    UNIQUE KEY unq_patient_phone(patient_phone)
);
-- Tạo bảng doctor
CREATE TABLE doctors (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_fullname VARCHAR(100) NOT NULL,
    doctor_date_of_birth DATE NOT NULL,
    doctor_gender VARCHAR(10) NOT NULL,
    doctor_phone VARCHAR(15) NOT NULL,
    doctor_address VARCHAR(255),
    doctor_specialty VARCHAR(100) NOT NULL,
	-- Check gender
    CONSTRAINT chk_doctor_gender
    CHECK (doctor_gender IN ('MALE', 'FEMALE', 'OTHER')),
    -- Check phone
    CONSTRAINT check_doctor_phone
    CHECK (doctor_phone REGEXP '^([0-9]{9}|0[0-9]{9}|\\+84[0-9]{9}|\\+84 [0-9]{9}|\\(\\+84\\)[0-9]{9}|\\(\\+84\\) [0-9]{9})$'),
    -- Tạo chỉ mục không trùng lặp cho phone
    UNIQUE KEY unq_doctor_phone(doctor_phone)
);
-- Tạo bảng appointments
CREATE TABLE appointments (
    appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_datetime DATETIME NOT NULL,
    appointment_reason VARCHAR(255) NOT NULL,
    appointment_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    appointment_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
	-- Foreign key appointment_patient
    CONSTRAINT fk_appointment_patient
	FOREIGN KEY (patient_id) REFERENCES patients(patient_id)
    -- Auto update patient_id khi patient_id bị thay đổi
    -- Không xóa patient_id khi còn lịch hẹn
    ON UPDATE CASCADE ON DELETE RESTRICT,
	-- Foreign key appointment_doctor
    CONSTRAINT fk_appointment_doctor
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
    -- Auto update doctor_id khi doctor_id bị thay đổi
    -- Không xóa doctor_id khi còn lịch hẹn
    ON UPDATE CASCADE ON DELETE RESTRICT,
	-- Check status
    CONSTRAINT chk_appointment_status
    CHECK (appointment_status IN ('PENDING', 'CONFIRMED', 'CANCELLED', 'COMPLETED')),
	-- Tạo chỉ mục cho patient_id
    INDEX idx_appointment_patient(patient_id),
	-- Tạo chỉ mục cho doctor_datetime
    INDEX idx_appointment_doctor_datetime(doctor_id, appointment_datetime),
    -- Tạo chỉ mục cho appointment_status
    INDEX idx_appointment_status(appointment_status)
);
-- Sử dụng // để kết thúc câu lệnh thay cho ;
DELIMITER // 
-- Auto check patients_insert
CREATE TRIGGER trg_check_patients_insert
BEFORE INSERT ON patients
FOR EACH ROW
BEGIN
	IF NEW.patient_date_of_birth > CURRENT_DATE
	THEN
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Date of birth must not be in the future.';
	END IF;
END//
-- Auto check patients_update
CREATE TRIGGER trg_check_patients_update
BEFORE UPDATE ON patients
FOR EACH ROW
BEGIN
	IF NEW.patient_date_of_birth > CURRENT_DATE
	THEN
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Date of birth must not be in the future.';
	END IF;
END//
-- Auto check doctors_insert
CREATE TRIGGER trg_check_doctors_insert
BEFORE INSERT ON doctors
FOR EACH ROW
BEGIN
	IF TIMESTAMPDIFF(YEAR, NEW.doctor_date_of_birth, CURRENT_DATE()) < 18
	THEN
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Age must be at least 18 years old.';
	END IF;
END//
-- Auto check doctors_update
CREATE TRIGGER trg_check_doctors_update
BEFORE UPDATE ON doctors
FOR EACH ROW
BEGIN
	IF TIMESTAMPDIFF(YEAR, NEW.doctor_date_of_birth, CURRENT_DATE()) < 18
	THEN
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Age must be at least 18 years old.';
	END IF;
END//
-- Auto check appointment_insert
CREATE TRIGGER trg_check_appointment_insert
BEFORE INSERT ON appointments
FOR EACH ROW
BEGIN
	-- Check appointment date
    IF NEW.appointment_datetime < CURRENT_TIMESTAMP()
    THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Appointment date must not be in the past.';
    END IF;
    -- Check trùng lịch hẹn
	IF NEW.appointment_status <> 'CANCELLED'
		AND EXISTS (
            SELECT 1
            FROM appointments
            WHERE doctor_id = NEW.doctor_id
              AND appointment_datetime = NEW.appointment_datetime
              AND appointment_status <> 'CANCELLED')
	THEN
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Appointment conflict';
	END IF;
END//
-- Auto check appointment_update
CREATE TRIGGER trg_check_appointment_update
BEFORE UPDATE ON appointments
FOR EACH ROW
BEGIN
	-- Check appointment date
    IF NEW.appointment_datetime < CURRENT_TIMESTAMP()
    THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Appointment date must not be in the past.';
    END IF;
    -- Check trùng lịch hẹn
	IF NEW.appointment_status <> 'CANCELLED'
		AND EXISTS (
            SELECT 1
            FROM appointments
            WHERE doctor_id = NEW.doctor_id
              AND appointment_datetime = NEW.appointment_datetime
              AND appointment_status <> 'CANCELLED')
	THEN
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Appointment conflict';
	END IF;
END//
-- Khôi phục ;
DELIMITER ;
-- Insert patient
INSERT INTO patients (patient_fullname, patient_date_of_birth, patient_gender, patient_phone, patient_address)
VALUES ('Pham Thi Hoa', '2000-10-25', 'FEMALE', '0912345678', 'Dien Khanh');
-- Insert doctors
INSERT INTO doctors (doctor_fullname, doctor_date_of_birth, doctor_gender, doctor_phone, doctor_address, doctor_specialty)
VALUES ('Nguyen Van An', '1985-05-12', 'MALE', '0901234567', 'Nha Trang', 'Cardiology'),
('Tran Thi Binh', '1990-08-20', 'FEMALE', '0901234568', 'Nha Trang', 'Dermatology'),
('Le Van Cuong', '1982-03-15', 'MALE', '0901234569', 'Ninh Hoa', 'Neurology');
-- Insert appointment
INSERT INTO appointments(patient_id, doctor_id, appointment_datetime, appointment_reason)
VALUES (1, 1, '2026-11-26 09:30:00', 'Regular health checkup');        