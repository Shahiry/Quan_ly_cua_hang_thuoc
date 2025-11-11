import javafx.beans.property.*;

public class DataType {
    public static class Thuoc {
        private final StringProperty id;
        private final StringProperty name;
        private final StringProperty unit;
        private final DoubleProperty price;
        private final IntegerProperty quantity;
        private final StringProperty expiry;

        public Thuoc(String id, String name, String unit, double price, int quantity, String expiry) {
            this.id = new SimpleStringProperty(id);
            this.name = new SimpleStringProperty(name);
            this.unit = new SimpleStringProperty(unit);
            this.price = new SimpleDoubleProperty(price);
            this.quantity = new SimpleIntegerProperty(quantity);
            this.expiry = new SimpleStringProperty(expiry);
        }

        public StringProperty idProperty() { return id; }
        public StringProperty nameProperty() { return name; }
        public StringProperty unitProperty() { return unit; }
        public DoubleProperty priceProperty() { return price; }
        public IntegerProperty quantityProperty() { return quantity; }
        public StringProperty expiryProperty() { return expiry; }
    }


    public static class HoaDon {
        private final StringProperty maThuoc;
        private final IntegerProperty soLuong;
        private final DoubleProperty giaBan;
        private final DoubleProperty thanhTien;
        private final StringProperty tenKhachHang;
        private final StringProperty ngayBan;

        public HoaDon(String tenKhachHang, String maThuoc, int soLuong, double giaBan, String ngayBan) {
            this.maThuoc = new SimpleStringProperty(maThuoc);
            this.soLuong = new SimpleIntegerProperty(soLuong);
            this.giaBan = new SimpleDoubleProperty(giaBan);
            this.thanhTien = new SimpleDoubleProperty(soLuong * giaBan);
            this.tenKhachHang = new SimpleStringProperty(tenKhachHang);
            this.ngayBan = new SimpleStringProperty(ngayBan);
        }

        // Getters
        public String getMaThuoc() { return maThuoc.get(); }
        public int getSoLuong() { return soLuong.get(); }
        public double getGiaBan() { return giaBan.get(); }
        public double getThanhTien() { return thanhTien.get(); }
        public String getTenKhachHang() { return tenKhachHang.get(); }
        public String getNgayBan() { return ngayBan.get(); }

        // Property methods for binding
        public StringProperty maThuocProperty() { return maThuoc; }
        public IntegerProperty soLuongProperty() { return soLuong; }
        public DoubleProperty giaBanProperty() { return giaBan; }
        public DoubleProperty thanhTienProperty() { return thanhTien; }
        public StringProperty tenKhachHangProperty() { return tenKhachHang; }
        public StringProperty ngayBanProperty() { return ngayBan; }

        // Setters (nếu cần cập nhật)
        public void setSoLuong(int sl) {
            this.soLuong.set(sl);
            this.thanhTien.set(sl * this.giaBan.get());
        }

        public void setGiaBan(double gia) {
            this.giaBan.set(gia);
            this.thanhTien.set(gia * this.soLuong.get());
        }

        public void setTenKhachHang(String ten) {
            this.tenKhachHang.set(ten);
        }

        public void setngayBan(String ngayBan) {
            this.tenKhachHang.set(ngayBan);
        }
    }
}
