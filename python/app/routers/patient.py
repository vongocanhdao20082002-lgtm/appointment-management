# Import các kiểu dữ liệu cần thiết trong fastapi
from fastapi import APIRouter, Depends, HTTPException
# Import kiểu dữ liệu Session của SQLAlchemy
from sqlalchemy.orm import Session
# Import hàm cung cấp session trong database.py
from app.database import get_db
# Import SQLAlchemy Model và Pydantic Schema
from app.models.patient import Patient
from app.schemas.patient import PatientCreate, PatientUpdate, PatientResponse
# Import exception xử lý lỗi ràng buộc db
from sqlalchemy.exc import IntegrityError
router = APIRouter(
    # Đường dẫn chung các api
    prefix="/api/patients",
    #Tên nhóm hiển thị trong Swagger UI
    tags=["Patients"]
)
# Function check patient id
def get_patient_or_404(patient_id: int, db: Session):
    # Lấy thông tin bệnh nhân từ db
    patient = db.get(Patient, patient_id)
    # Check bệnh nhân có tồn tại hay không
    if patient is None:
        raise HTTPException(
                    status_code = 404,
                    detail = "Patient not found."
                )
    return patient
# POST
@router.post(
    "/",
    response_model = PatientResponse,
    status_code = 201
)
# Create patient
def create_patient(
    # Nhận dữ liệu bệnh nhân từ Request Body
    patient_data: PatientCreate,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Chuyển dữ liệu Schema thành Dictionary
    patient = Patient(**patient_data.model_dump())
    try:
        # Thêm bệnh nhân vào Session
        db.add(patient)
        # Xác nhận, lưu vào db
        db.commit()
        # Đồng bộ dữ liệu từ db vào patient
        db.refresh(patient)
        # Trả kết quả cho Client
        return patient
    except IntegrityError:
        # Hoàn tác Transaction khi có lỗi
        db.rollback()
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 409,
            detail = "Patient data conflicts with existing records."
        )
# GET id
@router.get(
    "/{patient_id}",
    response_model = PatientResponse,
    status_code = 200
)
# Get patient id
def get_patient_id(
    # Nhận dữ liệu id bệnh nhân từ endpoint
    patient_id: int,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check patient id
    patient = get_patient_or_404(patient_id, db)
    # Trả kết quả cho Client
    return patient
# GET
@router.get(
    "/",
    response_model = list[PatientResponse],
    status_code = 200
)
# Get patient
def get_patient(
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Lấy thông tin bệnh nhân từ db
    patient = db.query(Patient).all()
    return patient
# PUT
@router.put(
    "/{patient_id}",
    response_model = PatientResponse,
    status_code = 200
)
# Update patient
def update_patient(
    # Nhận dữ liệu id bệnh nhân từ endpoint
    patient_id: int,
    # Nhận dữ liệu bệnh nhân từ Request Body
    patient_data: PatientUpdate,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check patient id
    patient = get_patient_or_404(patient_id, db)
    # Check dữ liệu đã sửa chưa
    if(patient.patient_fullname == patient_data.patient_fullname 
        and patient.patient_date_of_birth == patient_data.patient_date_of_birth
        and patient.patient_gender == patient_data.patient_gender
        and patient.patient_phone == patient_data.patient_phone
        and patient.patient_address == patient_data.patient_address):
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 400,
            detail = "Patient data has not been modified."
        )
    try:
        # Sửa bệnh nhân vào Session
        patient.patient_fullname = patient_data.patient_fullname 
        patient.patient_date_of_birth = patient_data.patient_date_of_birth
        patient.patient_gender = patient_data.patient_gender
        patient.patient_phone = patient_data.patient_phone
        patient.patient_address = patient_data.patient_address
        # Xác nhận, lưu vào db
        db.commit()
        # Đồng bộ dữ liệu từ db vào patient
        db.refresh(patient)
        # Trả kết quả cho Client
        return patient
    except IntegrityError:
        # Hoàn tác Transaction khi có lỗi
        db.rollback()
        # Trả thông báo lỗi cho Client
        raise HTTPException(
            status_code = 409,
            detail = "Patient data conflicts with existing records."
        )
# DELETE
@router.delete(
    "/{patient_id}",
    response_model = PatientResponse,
    status_code = 200
)
# Delete patient
def delete_patient(
    # Nhận dữ liệu id bệnh nhân từ endpoint
    patient_id: int,
    # Nhận Session qua Dependency Injection
    db: Session = Depends(get_db)
):
    # Check patient id
    patient = get_patient_or_404(patient_id, db)
    # Xóa thông tin bệnh nhân
    db.delete(patient)
    # Xác nhận, lưu vào db
    db.commit()
    # Trả kết quả cho Client
    return patient