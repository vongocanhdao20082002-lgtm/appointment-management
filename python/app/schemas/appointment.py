# Import kiểu dữ liệu ngày tháng
from datetime import datetime
# Import hàm Literal
from typing import Literal
# Import các thành phần trong Pydantic
from pydantic import BaseModel, ConfigDict
# Schema dùng để tiếp nhận dữ liệu tạo lịch hẹn
class AppointmentCreate(BaseModel):
    patient_id: int
    doctor_id: int
    appointment_datetime: datetime
    appointment_reason: str
    appointment_status: Literal[
        "PENDING", 
        "CONFIRMED", 
        "CANCELLED", 
        "COMPLETED"] = "PENDING"
# Schema dùng để tiếp nhận dữ liệu sửa lịch hẹn
class AppointmentUpdate(BaseModel):
    patient_id: int
    doctor_id: int
    appointment_datetime: datetime
    appointment_reason: str
    appointment_status: Literal[
        "PENDING", 
        "CONFIRMED", 
        "CANCELLED", 
        "COMPLETED"] = "PENDING"
# Schema dùng để trả dữ liệu lịch hẹn từ API
class AppointmentResponse(AppointmentCreate):
    appointment_id: int
    appointment_created_at: datetime
    # Đọc dữ liệu trực tiếp từ thuộc tính của SQLAlchemy Model
    model_config = ConfigDict(from_attributes=True)