# Import các kiểu dữ liệu cần thiết trong fastapi
from fastapi import APIRouter, Depends, HTTPException
# Import kiểu dữ liệu Session của SQLAlchemy
from sqlalchemy.orm import Session
# Import hàm cung cấp session trong database.py
from app.database import get_db
# Import SQLAlchemy Model và Pydantic Schema
from app.models.appointment import Appointment
from app.schemas.appointment import AppointmentCreate, AppointmentUpdate, AppointmentResponse
# Import exception xử lý lỗi ràng buộc db
from sqlalchemy.exc import IntegrityError
router = APIRouter(
    # Đường dẫn chung các api
    prefix="/api/appointments",
    #Tên nhóm hiển thị trong Swagger UI
    tags=["Appointments"]
)
# Function check appointment id
def get_appointment_or_404(appointment_id: int, db: Session):
    # Lấy thông tin lịch hẹn từ db
    appointment = db.get(Appointment, appointment_id)
    # Check lịch hẹn có tồn tại hay không
    if appointment is None:
        raise HTTPException(
                    status_code = 404,
                    detail = "Appointment not found."
                )
    return appointment
# POST
@router.post(
    "/",
    response_model = AppointmentResponse,
    status_code = 201
)
# Create appointment
def create_appointment(
    # Nhận dữ liệu lịch hẹn từ Request Body
    appointment_data: AppointmentCreate,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Chuyển dữ liệu Schema thành Dictionary
    appointment = Appointment(**appointment_data.model_dump())
    try:
        # Thêm lịch hẹn vào Session
        db.add(appointment)
        # Xác nhận, lưu vào db
        db.commit()
        # Đồng bộ dữ liệu từ db vào appointment
        db.refresh(appointment)
        # Trả kết quả cho Client
        return appointment
    except IntegrityError:
        # Hoàn tác Transaction khi có lỗi
        db.rollback()
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 409,
            detail = "Appointment data conflicts with existing records."
        )
# GET id
@router.get(
    "/{appointment_id}",
    response_model = AppointmentResponse,
    status_code = 200
)
# Get appointment id
def get_appointment_id(
    # Nhận dữ liệu id lịch hẹn từ endpoint
    appointment_id: int,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check appointment id
    appointment = get_appointment_or_404(appointment_id, db)
    # Trả kết quả cho Client
    return appointment
# GET
@router.get(
    "/",
    response_model = list[AppointmentResponse],
    status_code = 200
)
# Get appointment
def get_appointment(
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Lấy thông tin lịch hẹn từ db
    appointment = db.query(Appointment).all()
    return appointment
# PUT
@router.put(
    "/{appointment_id}",
    response_model = AppointmentResponse,
    status_code = 200
)
# Update appointment
def update_appointment(
    # Nhận dữ liệu id lịch hẹn từ endpoint
    appointment_id: int,
    # Nhận dữ liệu lịch hẹn từ Request Body
    appointment_data: AppointmentUpdate,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check appointment id
    appointment = get_appointment_or_404(appointment_id, db)
    # Check dữ liệu đã sửa chưa
    if(appointment.patient_id == appointment_data.patient_id 
        and appointment.doctor_id == appointment_data.doctor_id 
        and appointment.appointment_datetime == appointment_data.appointment_datetime
        and appointment.appointment_reason == appointment_data.appointment_reason
        and appointment.appointment_status == appointment_data.appointment_status):
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 400,
            detail = "Appointment data has not been modified."
        )
    try:
        # Sửa lịch hẹn vào Session
        appointment.patient_id = appointment_data.patient_id
        appointment.doctor_id = appointment_data.doctor_id
        appointment.appointment_datetime = appointment_data.appointment_datetime
        appointment.appointment_reason = appointment_data.appointment_reason
        appointment.appointment_status = appointment_data.appointment_status
        # Xác nhận, lưu vào db
        db.commit()
        # Đồng bộ dữ liệu từ db vào appointment
        db.refresh(appointment)
        # Trả kết quả cho Client
        return appointment
    except IntegrityError:
        # Hoàn tác Transaction khi có lỗi
        db.rollback()
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 409,
            detail = "Appointment data conflicts with existing records."
        )
# DELETE
@router.delete(
    "/{appointment_id}",
    response_model = AppointmentResponse,
    status_code = 200
)
# Delete appointment
def delete_appointment(
    # Nhận dữ liệu id lịch hẹn từ endpoint
    appointment_id: int,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check appointment id
    appointment = get_appointment_or_404(appointment_id, db)
    # Xóa thông tin lịch hẹn
    db.delete(appointment)
    # Xác nhận, lưu vào db
    db.commit()
    # Trả kết quả cho Client
    return appointment