# Cung cấp các hàm làm việc với hdh và biến môi trường 
import os
# Đọc data từ file .env
from dotenv import load_dotenv
# Import hàm tạo engine kết nối với db
from sqlalchemy import create_engine, URL
# Import hàm text để run câu lệnh sql
from sqlalchemy import text
# Import hàm tạo session
from sqlalchemy.orm import sessionmaker, DeclarativeBase
# Nạp dữ liệu
load_dotenv()
# Gán giá trị lấy từ các biến môi trường
db_user = os.getenv("db_user")
db_password = os.getenv("db_password")
db_host = os.getenv("db_host")
db_port = os.getenv("db_port")
db_name = os.getenv("db_name")
database_url = URL.create(
    drivername="mysql+pymysql",
    username=db_user,
    password=db_password,
    host=db_host,
    port=int(db_port),
    database=db_name
)
# Tạo đối tượng quản lý việc kết nối với db
engine = create_engine(database_url)
# Mở kết nối db để check
with engine.connect() as connection:
    # Check db now
    result = connection.execute(text("SELECT database();"))
    # In tên db
    print("Connected to:", result.scalar())
# Tạo công cụ sinh session để làm việc với db
SessionLocal = sessionmaker(
    autocommit = False,
    autoflush = False,
    bind = engine
)
# Class Base cho các model
class Base(DeclarativeBase):
    pass
# Hàm cung cấp Session cho API
def get_db():
    db = SessionLocal()
    try:
        yield db
    finally:
        db.close()