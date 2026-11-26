# Import các kiểu dữ liệu cần thiết trong fastapi
from fastapi import APIRouter, Depends, HTTPException
# Import kiểu dữ liệu Session của SQLAlchemy
from sqlalchemy.orm import Session
# Import hàm cung cấp session trong database.py
from app.database import get_db
# Import SQLAlchemy Model và Pydantic Schema
from app.models.doctor import Doctor
from app.schemas.doctor import DoctorCreate, DoctorUpdate, DoctorResponse
# Import exception xử lý lỗi ràng buộc db
from sqlalchemy.exc import IntegrityError
router = APIRouter(
    # Đường dẫn chung các api
    prefix="/api/doctors",
    #Tên nhóm hiển thị trong Swagger UI
    tags=["Doctors"]
)
# Function check doctor id
def get_doctor_or_404(doctor_id: int, db: Session):
    # Lấy thông tin bác sĩ từ db
    doctor = db.get(Doctor, doctor_id)
    # Check bác sĩ có tồn tại hay không
    if doctor is None:
        raise HTTPException(
                    status_code = 404,
                    detail = "Doctor not found."
                )
    return doctor
# POST
@router.post(
    "/",
    response_model = DoctorResponse,
    status_code = 201
)
# Create doctor
def create_doctor(
    # Nhận dữ liệu bác sĩ từ Request Body
    doctor_data: DoctorCreate,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Chuyển dữ liệu Schema thành Dictionary
    doctor = Doctor(**doctor_data.model_dump())
    try:
        # Thêm bác sĩ vào Session
        db.add(doctor)
        # Xác nhận, lưu vào db
        db.commit()
        # Đồng bộ dữ liệu từ db vào doctor
        db.refresh(doctor)
        # Trả kết quả cho Client
        return doctor
    except IntegrityError:
        # Hoàn tác Transaction khi có lỗi
        db.rollback()
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 409,
            detail = "doctor data conflicts with existing records."
        )
# GET id
@router.get(
    "/{doctor_id}",
    response_model = DoctorResponse,
    status_code = 200
)
# Get doctor id
def get_doctor_id(
    # Nhận dữ liệu id bác sĩ từ endpoint
    doctor_id: int,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check doctor id
    doctor = get_doctor_or_404(doctor_id, db)
    # Trả kết quả cho Client
    return doctor
# GET
@router.get(
    "/",
    response_model = list[DoctorResponse],
    status_code = 200
)
# Get doctor
def get_doctor(
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Lấy thông tin bác sĩ từ db
    doctor = db.query(Doctor).all()
    return doctor
# PUT
@router.put(
    "/{doctor_id}",
    response_model = DoctorResponse,
    status_code = 200
)
# Update doctor
def update_doctor(
    # Nhận dữ liệu id bác sĩ từ endpoint
    doctor_id: int,
    # Nhận dữ liệu bác sĩ từ Request Body
    doctor_data: DoctorUpdate,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check doctor id
    doctor = get_doctor_or_404(doctor_id, db)
    # Check dữ liệu đã sửa chưa
    if(doctor.doctor_fullname == doctor_data.doctor_fullname 
        and doctor.doctor_date_of_birth == doctor_data.doctor_date_of_birth
        and doctor.doctor_gender == doctor_data.doctor_gender
        and doctor.doctor_phone == doctor_data.doctor_phone
        and doctor.doctor_address == doctor_data.doctor_address
        and doctor.doctor_specialty == doctor_data.doctor_specialty):
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 400,
            detail = "Doctor data has not been modified."
        )
    try:
        # Sửa bác sĩ vào Session
        doctor.doctor_fullname = doctor_data.doctor_fullname 
        doctor.doctor_date_of_birth = doctor_data.doctor_date_of_birth
        doctor.doctor_gender = doctor_data.doctor_gender
        doctor.doctor_phone = doctor_data.doctor_phone
        doctor.doctor_address = doctor_data.doctor_address
        doctor.doctor_specialty = doctor_data.doctor_specialty
        # Xác nhận, lưu vào db
        db.commit()
        # Đồng bộ dữ liệu từ db vào doctor
        db.refresh(doctor)
        # Trả kết quả cho Client
        return doctor
    except IntegrityError:
        # Hoàn tác Transaction khi có lỗi
        db.rollback()
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 409,
            detail = "Doctor data conflicts with existing records."
        )
# DELETE
@router.delete(
    "/{doctor_id}",
    response_model = DoctorResponse,
    status_code = 200
)
# Delete doctor
def delete_doctor(
    # Nhận dữ liệu id bác sĩ từ endpoint
    doctor_id: int,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check doctor id
    doctor = get_doctor_or_404(doctor_id, db)
    # Xóa thông tin bác sĩ
    db.delete(doctor)
    # Xác nhận, lưu vào db
    db.commit()
    # Trả kết quả cho Client
    return doctor