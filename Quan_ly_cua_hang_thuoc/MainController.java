import java.time.format.DateTimeFormatter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class MainController {

    // Các phần tử trong Main.fxml
    @FXML private Button TaoHoaDon, TraCuuKhachHang, KhoThuoc, LichSuBanHang, Main;

    // Các phần tử trong ThemThuocMoi.fxml
    @FXML private TextField MaThuoc, TenThuoc, DonVi, GiaBan, SoLuong;
    @FXML private DatePicker HanDung;
    @FXML private Button ThemThuocMoi;
    

    // Các phần tử trong TaoHoaDon.fxml
    @FXML private TextField KhachHang, MaThuoc2, SoLuong2, GiaBan2, TongTien;
    @FXML private DatePicker NgayBan;

    // Các thành phần trong KhoThuoc.fxml
    @FXML private TableView<DataType.Thuoc> Bang;
    @FXML private TableColumn<DataType.Thuoc, String> colId, colName, colUnit, colExpiry;
    @FXML private TableColumn<DataType.Thuoc, Double> colPrice;
    @FXML private TableColumn<DataType.Thuoc, Integer> colQuantity;

    // Các thành phần của bảng HoaDon trong LichSuBanHang.fxml
    @FXML private TableView<DataType.HoaDon> Bang2;
    @FXML private TableColumn<DataType.HoaDon, String> colInvoiceId;   // Khách hàng
    @FXML private TableColumn<DataType.HoaDon, String> colDate;        // Mã thuốc
    @FXML private TableColumn<DataType.HoaDon, Integer> colCustomer;   // Số lượng
    @FXML private TableColumn<DataType.HoaDon, Double> colTotal;       // Giá / 1 sản phẩm
    @FXML private TableColumn<DataType.HoaDon, Double> colTotalAmount; // Tổng tiền
    @FXML private TableColumn<DataType.HoaDon, String> colNgayBan;     // Ngày bán


    public void initialize() {
        // Cấu hình bảng thuốc
        if (Bang != null) {
            colId.setCellValueFactory(cell -> cell.getValue().idProperty());
            colName.setCellValueFactory(cell -> cell.getValue().nameProperty());
            colUnit.setCellValueFactory(cell -> cell.getValue().unitProperty());
            colPrice.setCellValueFactory(cell -> cell.getValue().priceProperty().asObject());
            colQuantity.setCellValueFactory(cell -> cell.getValue().quantityProperty().asObject());
            colExpiry.setCellValueFactory(cell -> cell.getValue().expiryProperty());
            Bang.setItems(DataBase.danhSachThuoc);
        }

        // Cấu hình bảng hóa đơn
        if (Bang2 != null) {
            colInvoiceId.setCellValueFactory(cell -> cell.getValue().tenKhachHangProperty());
            colDate.setCellValueFactory(cell -> cell.getValue().maThuocProperty());
            colCustomer.setCellValueFactory(cell -> cell.getValue().soLuongProperty().asObject());
            colTotal.setCellValueFactory(cell -> cell.getValue().giaBanProperty().asObject());
            colTotalAmount.setCellValueFactory(cell -> cell.getValue().thanhTienProperty().asObject());
            colNgayBan.setCellValueFactory(cell -> cell.getValue().ngayBanProperty());
            Bang2.setItems(DataBase.danhSachHoaDon);
        }
    }


    @FXML
    private void handleClick(ActionEvent event) {
        try {
            Button btn = (Button) event.getSource();
            String id = btn.getId();
            Parent root = FXMLLoader.load(getClass().getResource(id + ".fxml"));
            Stage stage = (Stage) btn.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    String[] s = new String[6];

    @FXML
    private void add(ActionEvent event) {
            s[0] = MaThuoc.getText();
            s[1] = TenThuoc.getText();
            s[2] = DonVi.getText();
            s[3] = GiaBan.getText();
            s[4] = SoLuong.getText();
            s[5] = HanDung.getValue().format(DateTimeFormatter.ofPattern("d/M/yyyy"));

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("KhoThuoc.fxml"));
            Parent root = loader.load();

            DataBase.danhSachThuoc.add(new DataType.Thuoc(s[0], s[1], s[2], Integer.parseInt(s[3]), Integer.parseInt(s[4]), s[5]));

            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    @FXML
    private void add2(ActionEvent event) {
            s[0] = KhachHang.getText();
            s[1] = MaThuoc2.getText();
            s[2] = SoLuong2.getText();
            s[3] = GiaBan2.getText();
        //    s[4] = TongTien.getText();
            s[4] = NgayBan.getValue().format(DateTimeFormatter.ofPattern("d/M/yyyy"));

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LichSuBanHang.fxml"));
            Parent root = loader.load();
            
            DataBase.danhSachHoaDon.add(new DataType.HoaDon(s[0], s[1], Integer.parseInt(s[2]), Integer.parseInt(s[3]), s[4]));

            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    @FXML
    private void xoa(ActionEvent event) {
        DataType.Thuoc thuocDaChon = Bang.getSelectionModel().getSelectedItem();
        if (thuocDaChon != null) {
            DataBase.danhSachThuoc.remove(thuocDaChon);
        }
    }

    @FXML
    private void xoa2(ActionEvent event) {
        DataType.HoaDon hoaDonDaChon = Bang2.getSelectionModel().getSelectedItem();
        if (hoaDonDaChon != null) {
            DataBase.danhSachHoaDon.remove(hoaDonDaChon);
        }
    }

}
