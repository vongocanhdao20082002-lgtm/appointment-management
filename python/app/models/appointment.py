# Import kiểu dữ liệu
from sqlalchemy import Column, Integer,String, DateTime
# Import Base
from app.database import Base
# Import check ràng buộc
from sqlalchemy import CheckConstraint, func, ForeignKey
class Appointment(Base):
    __tablename__ = "appointments"
    appointment_id = Column(Integer, primary_key=True, autoincrement=True)
    patient_id = Column(Integer, 
        ForeignKey(
            "patients.patient_id", 
            onupdate="CASCADE", 
            ondelete="RESTRICT"),
        nullable=False)
    doctor_id = Column(Integer, 
        ForeignKey(
            "doctors.doctor_id",
            onupdate="CASCADE",
            ondelete="RESTRICT"),
        nullable=False)
    appointment_datetime = Column(DateTime, nullable=False)
    appointment_reason = Column(String(255), nullable=False)
    appointment_status = Column(String(20), nullable=False, default="PENDING")
    appointment_created_at = Column(DateTime, nullable=False, server_default=func.current_timestamp())
    __table_args__ = (
        CheckConstraint("appointment_status IN ('PENDING', 'CONFIRMED', 'CANCELLED', 'COMPLETED')", name="chk_appointment_status"),
    )