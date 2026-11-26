# Import kiểu dữ liệu ngày tháng
from datetime import date
# Import hàm Literal
from typing import Literal
# Import các thành phần trong Pydantic
from pydantic import BaseModel, ConfigDict, Field
# Schema dùng để tiếp nhận dữ liệu tạo bệnh nhân
class PatientCreate(BaseModel):
    patient_fullname: str
    patient_date_of_birth: date
    patient_gender: Literal[
        "MALE",
        "FEMALE", 
        "OTHER"]
    patient_phone: str = Field(pattern=r"^([0-9]{9}|0[0-9]{9}|\+84[0-9]{9}|\+84 [0-9]{9}|\(\+84\)[0-9]{9}|\(\+84\) [0-9]{9})$")
    patient_address: str | None = None    
# Schema dùng để tiếp nhận dữ liệu cập nhật bệnh nhân
class PatientUpdate(BaseModel):
    patient_fullname: str
    patient_date_of_birth: date
    patient_gender: Literal[
        "MALE",
        "FEMALE", 
        "OTHER"]
    patient_phone: str = Field(pattern=r"^([0-9]{9}|0[0-9]{9}|\+84[0-9]{9}|\+84 [0-9]{9}|\(\+84\)[0-9]{9}|\(\+84\) [0-9]{9})$")
    patient_address: str | None = None
# Schema dùng để trả dữ liệu bệnh nhân theo id từ API
class PatientResponse(PatientCreate):
    patient_id: int
    # Đọc dữ liệu trực tiếp từ thuộc tính của SQLAlchemy Model
    model_config = ConfigDict(from_attributes=True)