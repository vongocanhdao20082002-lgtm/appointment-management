# Import kiểu dữ liệu
from sqlalchemy import Column, Integer,String, Date
# Import Base
from app.database import Base
# Import check ràng buộc
from sqlalchemy import CheckConstraint, UniqueConstraint
class Doctor(Base):
    __tablename__ = "doctors"
    doctor_id = Column(Integer, primary_key=True, autoincrement=True)
    doctor_fullname = Column(String(100), nullable=False)
    doctor_date_of_birth = Column(Date, nullable=False)
    doctor_gender = Column(String(10), nullable=False)
    doctor_phone = Column(String(15), nullable=False)
    doctor_address = Column(String(255))
    doctor_specialty = Column(String(100), nullable=False)
    __table_args__ = (
        UniqueConstraint("doctor_phone", name="unq_doctor_phone"),
        CheckConstraint(
            "doctor_gender IN ('MALE', 'FEMALE', 'OTHER')",
            name = "chk_doctor_gender"
        ),
        CheckConstraint(
            "doctor_phone REGEXP '^([0-9]{9}|0[0-9]{9}|\\+84[0-9]{9}|\\+84 [0-9]{9}|\\(\\+84\\)[0-9]{9}|\\(\\+84\\) [0-9]{9})$'",
            name = "check_doctor_phone"
        )
    )