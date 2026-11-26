# Import kiểu dữ liệu
from sqlalchemy import Column, Integer,String, Date
# Import Base
from app.database import Base
# Import check ràng buộc
from sqlalchemy import CheckConstraint, UniqueConstraint
class Patient(Base):
    __tablename__ = "patients"
    patient_id = Column(Integer, primary_key=True, autoincrement=True)
    patient_fullname = Column(String(100), nullable=False)
    patient_date_of_birth = Column(Date, nullable=False)
    patient_gender = Column(String(10), nullable=False)
    patient_phone = Column(String(15), nullable=False)
    patient_address = Column(String(255))
    __table_args__ = (
        UniqueConstraint("patient_phone", name="unq_patient_phone"),
        CheckConstraint(
            "patient_gender IN ('MALE', 'FEMALE', 'OTHER')",
            name = "chk_patient_gender"
        ),
        CheckConstraint(
            "patient_phone REGEXP '^([0-9]{9}|0[0-9]{9}|\\+84[0-9]{9}|\\+84 [0-9]{9}|\\(\\+84\\)[0-9]{9}|\\(\\+84\\) [0-9]{9})$'",
            name = "check_patient_phone"
        )
    )