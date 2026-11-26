# Import kiểu dữ liệu ngày tháng
from datetime import date
# Import hàm Literal
from typing import Literal
# Import các thành phần trong Pydantic
from pydantic import BaseModel, ConfigDict, Field
# Schema dùng để tiếp nhận dữ liệu tạo bác sĩ
class DoctorCreate(BaseModel):
    doctor_fullname: str
    doctor_date_of_birth: date
    doctor_gender: Literal[
        "MALE", 
        "FEMALE", 
        "OTHER"]
    doctor_phone: str = Field(pattern=r"^([0-9]{9}|0[0-9]{9}|\+84[0-9]{9}|\+84 [0-9]{9}|\(\+84\)[0-9]{9}|\(\+84\) [0-9]{9})$")
    doctor_address: str | None = None
    doctor_specialty: str
# Schema dùng để tiếp nhận dữ liệu sửa bác sĩ
class DoctorUpdate(BaseModel):
    doctor_fullname: str
    doctor_date_of_birth: date
    doctor_gender: Literal[
        "MALE", 
        "FEMALE", 
        "OTHER"]
    doctor_phone: str = Field(pattern=r"^([0-9]{9}|0[0-9]{9}|\+84[0-9]{9}|\+84 [0-9]{9}|\(\+84\)[0-9]{9}|\(\+84\) [0-9]{9})$")
    doctor_address: str | None = None
    doctor_specialty: str
# Schema dùng để trả dữ liệu bác sĩ từ API
class DoctorResponse(DoctorCreate):
    doctor_id: int
    # Đọc dữ liệu trực tiếp từ thuộc tính của SQLAlchemy Model
    model_config = ConfigDict(from_attributes=True)