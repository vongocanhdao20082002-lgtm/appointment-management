# Import FastAPI
from fastapi import FastAPI
# Import patient router
from app.routers.patient import router as patient_router
from app.routers.doctor import router as doctor_router
from app.routers.appointment import router as appointment_router
# Khởi tọa app FastAPI
app = FastAPI(
    # Mô tả app
    title="Appointment Management API",
    description="API for managing patients, doctors and appointments",
    version="1.0.0"
)
# Đăng ký patient router
app.include_router(patient_router)
# Đăng ký doctor router
app.include_router(doctor_router)
# Đăng ký appointment router
app.include_router(appointment_router)