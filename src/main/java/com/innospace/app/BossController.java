package com.innospace.app;

import BUS.FinancialReportBUS;
import BUS.MonthlyRentBillBUS;
import DTO.FinancialReport;
import DTO.MonthlyRentBill;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.module.ModuleDescriptor.Exports;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.util.*;

import BUS.FacilityBUS;
import BUS.SpaceManagerBUS;
import DTO.Facility;
import DTO.SpaceManager;
import javafx.stage.Stage;

import javax.swing.*;

public class BossController implements Initializable {

    private static BossController instance;

    public static BossController getInstance() {
        if (instance == null) {
            instance = new BossController();
        }
        return instance;
    }

    private static String ID;

    public void setID(String ID) {
        BossController.ID = ID;
    }

    public String getID() {
        return ID;
    }

    private volatile boolean stop = false;
    private volatile Thread thread;
    private String buildingId;
    private ObservableList<Facility> buildingsList;
    private Facility selectedFacilityToDelete;
    private DTO.SpaceManager selectedFacilityToDelete1;
    private FinancialReport selecFinancialReport;
    private ObservableList<DTO.SpaceManager> buildingManagersList;
    private ObservableList<SpaceManager> buildingManagerList;
    private ObservableList<FinancialReport> financialReportsList;

    public String getFacilityId() {
        return buildingId;
    }

    public void setFacilityId(String buildingId) {
        this.buildingId = buildingId;
    }

    int dem = 0;
    @FXML
    private BorderPane bp;
    @FXML
    private Pane mp;

    @FXML
    private void page0(MouseEvent event) {
        stop = false;
        TimeNow();
        bp.setCenter(mp);
    }

    @FXML
    private void page1(MouseEvent event) throws IOException {
        loadPage("Boss-view-Page1");
    }

    @FXML
    private void page2(MouseEvent event) throws IOException {
        loadPage("Boss-view-Page2");
    }

    @FXML
    private void page3(MouseEvent event) throws IOException {
        loadPage("Boss-view-Page3");
    }

    @FXML
    private void page4(MouseEvent event) throws IOException {
        loadPage("Boss-view-Page4");
    }
    @FXML
    void loadHour(MouseEvent event) {
        TimeNow();
        drawLineChartOfMonthlyOpex();
        updateNumberOfStatus();
        updateMonthlyRevenueLabel();
    }

    @FXML
    private TableView<Facility> table__view = new TableView<>();

    @FXML
    private TableView<DTO.SpaceManager> table__view2 = new TableView<>();

    @FXML
    private TableColumn<Facility, String> maToaNhaColumn = new TableColumn<>();

    @FXML
    private TableColumn<Facility, String> tenColumn = new TableColumn<>();

    @FXML
    private TableColumn<Facility, String> thanhPhoColumn = new TableColumn<>();

    @FXML
    private TableColumn<Facility, String> quanColumn = new TableColumn<>();

    @FXML
    private TableColumn<Facility, String> diaChiColumn = new TableColumn<>();

    @FXML
    private TableColumn<Facility, Integer> soLuongCanHoColumn = new TableColumn<>();
    @FXML
    private TextField TxtField__P1__1 = new TextField();

    @FXML
    private TextField TxtField__P1__search = new TextField();
    @FXML
    TextField seacrch_namepage1 = new TextField();

    @FXML
    private TextField TxtField__P1__2 = new TextField();
    @FXML
    private TextField TxtField__P1__3 = new TextField();
    @FXML
    private ComboBox<String> TxtField__P1__4 = new ComboBox<>();
    @FXML
    private TextField TxtField__P1__5 = new TextField();
    @FXML
    private TextField TxtField__P1__6 = new TextField();

    @FXML
    private TableColumn<DTO.SpaceManager, String> buildingManagerIdColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, String> buildingIdColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, String> lastNameColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, String> firstNameColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, String> phoneNumberColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, LocalDate> dobColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, String> genderColumn = new TableColumn<>();
    @FXML
    private TableColumn<DTO.SpaceManager, String> positionColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, String> citizenIdentityCardColumn = new TableColumn<>();

    @FXML
    private TableColumn<DTO.SpaceManager, Float> salaryColumn = new TableColumn<>();

    @FXML
    private TextField TxtField__b1 = new TextField();

    @FXML

    private TextField TxtField__b2 = new TextField();
    @FXML

    private TextField TxtField__b3 = new TextField();
    @FXML

    private TextField TxtField__b4 = new TextField();
    @FXML

    private TextField TxtField__b5 = new TextField();
    @FXML

    private TextField TxtField__b6 = new TextField();
    @FXML

    private TextField TxtField__b7 = new TextField();
    @FXML
    private DatePicker datePickerDOB = new DatePicker();

    @FXML
    private ComboBox<String> fruitCombo = new ComboBox<>();
    @FXML
    private ComboBox<String> box_dress = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P1__1 = new ComboBox<>();
    @FXML
    private ComboBox<String> comboBox__P1__2 = new ComboBox<>();
    @FXML
    private Label time, numberOfFacilitys, monthlyRevenueLabel = new Label();
    @FXML
    private PieChart pieChart = new PieChart();

    @FXML
    private PieChart numberOfStatusLabel = new PieChart();
    @FXML
    private BarChart barChartOfMonthlyOpex;
    private BarChart<String, Number> barChart;

    // Page 3

    @FXML
    private TableView<FinancialReport> table__view3 = new TableView<>();
    @FXML
    private TableColumn<FinancialReport, String> maBaoCaoColumn =new TableColumn<>();
    @FXML
    private TableColumn<FinancialReport, String> maQuanLiColumn = new TableColumn<>();
    @FXML
    private TableColumn<FinancialReport, String> maToaNha1Column = new TableColumn<>();
    @FXML
    private TableColumn<FinancialReport, Date> ngayColumn = new TableColumn<>();
    @FXML
    private TableColumn<FinancialReport, Float> doanhThuColumn = new TableColumn<>();
    @FXML
    private TableColumn<FinancialReport, Float> monthlyOpexColumn = new TableColumn<>();
    @FXML
    private TableColumn<FinancialReport, Float> loiNhuanColumn = new TableColumn<>();

    @FXML
    private TextField TxtField__r1 = new TextField();
    @FXML
    private TextField TxtField__r2 = new TextField();
    @FXML
    private TextField TxtField__r3 = new TextField();
    @FXML
    private TextField TxtField__r4 = new TextField();
    @FXML
    private TextField TxtField__r5 = new TextField();
    @FXML
    private TextField TxtField__r6 = new TextField();
    @FXML
    private DatePicker Date_page3 = new DatePicker();
    @FXML
    private DatePicker date1 = new DatePicker();
    @FXML
    private DatePicker date2 = new DatePicker();

    private void loadPage(String page) throws IOException {
        stop = true;
        Parent root = null;
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(page + ".fxml")));
        bp.setCenter(root);
    }

    @FXML
    void Close_Clicked(MouseEvent event) {
        stop = true;
    }

    public void totalOfBuldings() {
        if (numberOfFacilitys == null) {
            return;
        }
        try {
            FacilityBUS buildingBUS = new FacilityBUS();
            ArrayList<Facility> buildings = buildingBUS.getAll();

            int total = 0;

            for(Facility building : buildings){
                total += building.getNumberOfWorkspace_Facility();
            }
            numberOfFacilitys.setText(String.valueOf(total));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void TimeNow() {
        thread = new Thread(() -> {
            SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss a");
            while (!stop) {
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    System.out.println(e);
                }
                final String timenow = sdf.format((new Date()));
                Platform.runLater(() -> {
                    if (time != null)
                        time.setText(timenow);
                });
            }
        });
        thread.start();
        datePage0.setText(LocalDate.now().toString());
    }

    public void updateMonthlyRevenueLabel() {
        if (monthlyRevenueLabel == null) {
            return;
        }
        try {
            FinancialReportBUS financialReportBUS = new FinancialReportBUS();
            ArrayList<FinancialReport> financialReports = financialReportBUS.getAll();

            // Lấy ngày hiện tại
            LocalDate currentDate = LocalDate.now();

            // Lọc danh sách financialReports để chỉ chọn ra các báo cáo tài chính có ngày
            // tương ứng với tháng hiện tại
            ArrayList<FinancialReport> currentMonthReports = new ArrayList<>();
            for (FinancialReport report : financialReports) {
                LocalDate reportDate = LocalDate.parse(report.getDate().toString());
                YearMonth reportYearMonth = YearMonth.from(reportDate);
                YearMonth currentYearMonth = YearMonth.from(currentDate);
                if (reportYearMonth.equals(currentYearMonth)) {
                    currentMonthReports.add(report);
                }
            }

            // Kiểm tra xem có báo cáo nào cho tháng hiện tại không
            if (!currentMonthReports.isEmpty()) {
                // Lấy giá trị monthlyRevenue của báo cáo đầu tiên trong danh sách và gán vào
                // monthlyRevenueLabel
                double monthlyRevenue = currentMonthReports.get(0).getMonthlyRevenue();
                monthlyRevenueLabel.setText(String.valueOf(monthlyRevenue));
            } else {
                monthlyRevenueLabel.setText("N/A");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateNumberOfStatus() {
        if (numberOfStatusLabel == null) {
            return;
        }
        try {
            MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
            ArrayList<MonthlyRentBill> monthlyRentBills = monthlyRentBillBUS.getAll();

            int paid = 0, pending = 0, unpaid = 0;
            for (MonthlyRentBill monthlyRentBill : monthlyRentBills) {
                String status = monthlyRentBill.getStatus();
                if (Objects.equals(status, "Paid")) {
                    paid++;
                } else if (Objects.equals(status, "Pending")) {
                    pending++;
                } else {
                    unpaid++;
                }
            }
            // Tạo các đối tượng PieChart.Data với chú thích tương ứng
            PieChart.Data paidData = new PieChart.Data("Paid (" + paid + ")", paid);
            PieChart.Data pendingData = new PieChart.Data("Pending (" + pending + ")", pending);
            PieChart.Data unpaidData = new PieChart.Data("Unpaid (" + unpaid + ")", unpaid);

            // Thêm các đối tượng PieChart.Data vào danh sách pieChartData
            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    paidData, pendingData, unpaidData
            );

            // Cập nhật dữ liệu cho numberOfStatusLabel
            numberOfStatusLabel.setData(pieChartData);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void drawLineChartOfMonthlyOpex() {
        if (barChartOfMonthlyOpex == null) {
            return;
        }

        try {
            ArrayList<FinancialReport> financialReports = FinancialReportBUS.getInstance().getAll();

            // Tạo danh sách chứa dữ liệu cho Bar Chart
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName("Phí Vận Hành Hàng Tháng");

            // Lấy 12 báo cáo tài chính gần nhất
            int startIndex = Math.max(financialReports.size() - 12, 0);
            for (int i = startIndex; i < financialReports.size(); i++) {
                FinancialReport report = financialReports.get(i);
                // Lấy tháng từ ngày báo cáo
                String month = report.getDate().toString().substring(5, 7);
                // Thêm dữ liệu cho series
                series.getData().add(new XYChart.Data<>(month, report.getMonthlyOpex()));
            }

            // Sắp xếp lại dữ liệu theo tháng
            series.getData().sort(Comparator.comparing(data -> Integer.parseInt(data.getXValue())));

            // Xóa dữ liệu cũ trước khi cập nhật
            barChartOfMonthlyOpex.getData().clear();
            // Thêm series vào Bar Chart
            barChartOfMonthlyOpex.getData().add(series);

            // Xóa chú thích của Bar Chart
            barChartOfMonthlyOpex.setLegendVisible(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private Label datePage0 = new Label();


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        buildingsList = FXCollections.observableArrayList();
        buildingManagersList = FXCollections.observableArrayList();
        financialReportsList = FXCollections.observableArrayList();
        // Loading Page 0 From Nam
        updateMonthlyRevenueLabel();
        updateNumberOfStatus();
        drawLineChartOfMonthlyOpex();

        loadSpaceManagers();
        loadFacility();
        loadDinancialReport();

        showcomboboxSpaceManager();
        showcombobox();
        box_page1();
        keyenter();
        keyenter1();
        box_page0();

    }

    public void keyenter() {
        Platform.runLater(() -> {
            TxtField__P1__search.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ENTER) {
                    handleSearch();
                   
                }
            });
        });

    }

    public void keyenter1() {
        Platform.runLater(() -> {
            seacrch_namepage1.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ENTER) {

                    handleseacrhName();
                }
            });
        });

    }

    public void showcomboboxSpaceManager() {
        Platform.runLater(() -> {
            if (fruitCombo != null) {
                ObservableList<String> genders = FXCollections.observableArrayList(
                        "Nam",
                        "Nữ");
                fruitCombo.setItems(genders);
            } else {
                System.err.println("fruitCombo is null. Check FXML and controller connection.");
            }
        });
    }

    public void box_page1() {
        Platform.runLater(() -> {
            if (box_dress != null) {
                ObservableList<String> districts = FXCollections.observableArrayList(
                        "Tất Cả",
                        "Quận 1",
                        "Quận 2",
                        "Quận 3",
                        "Quận 4",
                        "Quận 5",
                        "Quận 6",
                        "Quận 7",
                        "Quận 8",
                        "Quận 9",
                        "Quận 10",
                        "Quận 11",
                        "Quận 12",
                        "Quận Bình Tân",
                        "Quận Bình Thạnh",
                        "Quận Gò Vấp",
                        "Quận Phú Nhuận",
                        "Quận Tân Bình",
                        "Quận Tân Phú",
                        "Quận Thủ Đức");
                box_dress.setItems(districts);
            } else {
                System.err.println("box_dressmbo is null. Check FXML and controller connection.");
            }
        });
    }

    public void box_page0() {
        Platform.runLater(() -> {
            if (TxtField__P1__4 != null) {
                ObservableList<String> districts = FXCollections.observableArrayList(
                     
                        "Quận 1",
                        "Quận 2",
                        "Quận 3",
                        "Quận 4",
                        "Quận 5",
                        "Quận 6",
                        "Quận 7",
                        "Quận 8",
                        "Quận 9",
                        "Quận 10",
                        "Quận 11",
                        "Quận 12",
                        "Quận Bình Tân",
                        "Quận Bình Thạnh",
                        "Quận Gò Vấp",
                        "Quận Phú Nhuận",
                        "Quận Tân Bình",
                        "Quận Tân Phú",
                        "Quận Thủ Đức");
                TxtField__P1__4.setItems(districts);
            } else {
                System.err.println("box_dressmbo is null. Check FXML and controller connection.");
            }
        });
    }

    public void showcombobox() {
        Platform.runLater(() -> {
            if (comboBox__P1__1 != null) {
                ObservableList<String> genders = FXCollections.observableArrayList(
                        "Tất Cả",
                        "Nam",
                        "Nữ");
                comboBox__P1__1.setItems(genders);
            } else {
                System.err.println("comboBox__P1__1 is null. Check FXML and controller connection.");
            }
        });
    }

    public void confirmAndDelete(Object itemToDelete, String confirmMessage, Runnable onDelete) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Xác Nhận Xóa");
        alert.setHeaderText(confirmMessage);
        alert.setContentText("Hành động này không thể hoàn tác.");
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                onDelete.run();
            } else {
                System.out.println("Hủy bỏ xóa.");
            }
        });
    }

    public void loadFacility() {
        try {
            FacilityBUS buildingBUS = new FacilityBUS();
            ArrayList<Facility> buildings = buildingBUS.getAll();
            buildingsList.addAll(buildings);
            ObservableList<Facility> observableFacilityList = FXCollections.observableArrayList(buildingsList);
            maToaNhaColumn.setCellValueFactory(new PropertyValueFactory<>("facilityId"));
            tenColumn.setCellValueFactory(new PropertyValueFactory<>("nameFacility"));
            thanhPhoColumn.setCellValueFactory(new PropertyValueFactory<>("city_Facility"));
            quanColumn.setCellValueFactory(new PropertyValueFactory<>("district_Facility"));
            diaChiColumn.setCellValueFactory(new PropertyValueFactory<>("address_Facility"));
            soLuongCanHoColumn.setCellValueFactory(new PropertyValueFactory<>("numberOfWorkspace_Facility"));
            table__view.setItems(observableFacilityList);
            handleFacility();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadSpaceManagers() {
        try {
            SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
            ArrayList<DTO.SpaceManager> buildingManagers = buildingManagerBUS.getAll();
            buildingManagersList.addAll(buildingManagers);
            ObservableList<DTO.SpaceManager> building = FXCollections.observableArrayList(buildingManagersList);
            // Thiết lập các cột cho TableView
            buildingManagerIdColumn.setCellValueFactory(new PropertyValueFactory<>("spaceManagerId"));
            buildingIdColumn.setCellValueFactory(new PropertyValueFactory<>("facilityId"));
            lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
            firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
            phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
            dobColumn.setCellValueFactory(new PropertyValueFactory<>("dob"));
            genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
            citizenIdentityCardColumn.setCellValueFactory(new PropertyValueFactory<>("citizenIdentityCard"));

            salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
            table__view2.setItems(building);
            handbuildingmanager();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadDinancialReport() {
        try {
            FinancialReportBUS financialReportBUS = new FinancialReportBUS();
            ArrayList<FinancialReport> FinancialReport = financialReportBUS.getAll();
            financialReportsList.addAll(FinancialReport);
            ObservableList<FinancialReport> financia = FXCollections.observableArrayList(financialReportsList);
            maBaoCaoColumn.setCellValueFactory(new PropertyValueFactory<>("financialReportID"));
            maQuanLiColumn.setCellValueFactory(new PropertyValueFactory<>("spaceManagerID"));
            maToaNha1Column.setCellValueFactory(new PropertyValueFactory<>("facilityID"));
            ngayColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
            doanhThuColumn.setCellValueFactory(new PropertyValueFactory<>("monthlyRevenue"));
            monthlyOpexColumn.setCellValueFactory(new PropertyValueFactory<>("monthlyOpex"));
            loiNhuanColumn.setCellValueFactory(new PropertyValueFactory<>("monthlyProfit"));
            table__view3.setItems(financia);
            handleFianceRerport();
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void handleFacility() {
        table__view.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                Facility selectedRow = table__view.getSelectionModel().getSelectedItem();
                if (selectedRow != null) {
                    TxtField__P1__1.setText(selectedRow.getFacilityId());
                    TxtField__P1__2.setText(selectedRow.getNameFacility());
                    TxtField__P1__3.setText(selectedRow.getCity_Facility());
                    // Sử dụng setValue để chọn giá trị trong ComboBox
                    TxtField__P1__4.setValue(selectedRow.getDistrict_Facility()); // districtComboBox là tên của
                                                                                   // ComboBox của bạn
                    TxtField__P1__5.setText(selectedRow.getAddress_Facility());
                    int numberOfWorkspaces = selectedRow.getNumberOfWorkspace_Facility();
                    TxtField__P1__6.setText(String.valueOf(numberOfWorkspaces));
                    selectedFacilityToDelete = selectedRow;
                }
            }
        });
    }

    public void handbuildingmanager() {
        table__view2.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                DTO.SpaceManager selectedRow = table__view2.getSelectionModel().getSelectedItem();
                if (selectedRow != null) {

                    TxtField__b1.setText(selectedRow.getSpaceManagerId());
                    TxtField__b2.setText(selectedRow.getFacilityId());
                    TxtField__b3.setText(selectedRow.getFirstName());
                    TxtField__b4.setText(selectedRow.getLastName());
                    TxtField__b5.setText(selectedRow.getPhoneNumber());
                    TxtField__b6.setText(selectedRow.getCitizenIdentityCard());
                    double salary = selectedRow.getSalary();
                    DecimalFormat df = new DecimalFormat("#,##0.00"); // Định dạng số với 2 chữ số sau dấu thập phân
                    String formattedSalary = df.format(salary);
                    TxtField__b7.setText(formattedSalary);
                    datePickerDOB.setValue(selectedRow.getDob());
                    String genderValue = selectedRow.getGender();
                    if (genderValue != null && !genderValue.isEmpty()) {
                        fruitCombo.setValue(genderValue);
                    } else {
                        fruitCombo.getSelectionModel().clearSelection();
                    }
                    selectedFacilityToDelete1 = selectedRow;

                }
            }
        });
    }

    public void handleFianceRerport() {
        table__view3.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                FinancialReport selectedRow = table__view3.getSelectionModel().getSelectedItem();
                if (selectedRow != null) {

                    TxtField__r1.setText(selectedRow.getFinancialReportID());
                    TxtField__r2.setText(selectedRow.getFacilityID());
                    TxtField__r4.setText(selectedRow.getSpaceManagerID());

                    double opex = selectedRow.getMonthlyOpex();
                    DecimalFormat df = new DecimalFormat("#,##0.00");
                    String formattedSalary = df.format(opex);
                    TxtField__r3.setText(formattedSalary);



                    Date_page3.setValue(selectedRow.getDate());
                    selecFinancialReport = selectedRow;

                }
            }
        });
    }

    private void showAlert(String title, String message, AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void updateFacilityList() {
        try {

            buildingsList.clear();
            FacilityBUS buildingBUS = new FacilityBUS();
            ArrayList<Facility> buildings = buildingBUS.getAll();
            buildingsList.addAll(buildings);
            ObservableList<Facility> observableFacilityList = FXCollections.observableArrayList(buildingsList);
            table__view.setItems(observableFacilityList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
private boolean containsNumber(String s) {
    for (char c : s.toCharArray()) {
        if (Character.isDigit(c)) {
            return true;
        }
    }
    return false;
}
    // =======Facility======
    public void handleaddFacility() {
        try {
            String buildingId = TxtField__P1__1.getText();
            String nameFacility = TxtField__P1__2.getText();
            String city_Facility = TxtField__P1__3.getText();
            String district_Facility = TxtField__P1__4.getValue();
            if (district_Facility == null || district_Facility.isEmpty()) {
                showAlert("Lỗi", "Vui lòng chọn quận.", AlertType.ERROR);
                return;
            }
            String address_Facility = TxtField__P1__5.getText();
            int numberOfWorkspace_Facility = Integer.parseInt(TxtField__P1__6.getText());

            if (buildingId.isEmpty() || nameFacility.isEmpty() || city_Facility.isEmpty() || district_Facility.isEmpty()
                    || address_Facility.isEmpty()) {
                showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
                return;
            }

            if (numberOfWorkspace_Facility <= 0) {
                showAlert("Lỗi", "Số lượng không gian phải là một số nguyên dương.", AlertType.ERROR);
                return;
            }
            if (containsNumber(nameFacility)) {
                showAlert("Lỗi", "Tên cơ sở không được chứa số.", AlertType.ERROR);
                return;
            }
            Facility newFacility = new Facility();
            newFacility.setFacilityId(buildingId);
            newFacility.setNameFacility(nameFacility);
            newFacility.setCity_Facility(city_Facility);
            newFacility.setDistrict_Facility(district_Facility);
            newFacility.setAddress_Facility(address_Facility);
            newFacility.setNumberOfWorkspace_Facility(numberOfWorkspace_Facility);

            FacilityBUS buildingBUS = new FacilityBUS();
            boolean insertResult = buildingBUS.insert(newFacility);

            if (insertResult) {
                showAlert("Thành Công", "Đã Thêm Thành Công", AlertType.CONFIRMATION);
                updateFacilityList();

            } else {
                showAlert("Lỗi", "Mã đã tồn tại trong cơ sở dữ liệu.", AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            System.err.println("Lỗi: Số lượng không gian phải là một số nguyên.");
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void handleDelete() {
        if (selectedFacilityToDelete == null) {
    
            showAlert("Lỗi", "Không có cơ sở nào được chọn để xóa.", AlertType.ERROR);
            return;
        }

        confirmAndDelete(selectedFacilityToDelete, "Bạn có chắc chắn muốn xóa cơ sở này không?", () -> {
            FacilityBUS buildingBUS = new FacilityBUS();
            boolean deleteResult = buildingBUS.delete(selectedFacilityToDelete);

            if (deleteResult) {
                showAlert("Thành Công", "Xóa Thành Công", AlertType.CONFIRMATION);
                resetTextfield();
                updateFacilityList();
            } else {
                showAlert("Thất Bại", "Không Thể Xóa", AlertType.ERROR);
            }
        });
    }

    public void resetTextfield() {
        TxtField__P1__1.setText("");
        TxtField__P1__2.setText("");
        TxtField__P1__3.setText("");
  
       
        TxtField__P1__5.setText("");
        TxtField__P1__6.setText("");
    }

    public void handleEdit() {
        if (selectedFacilityToDelete == null) {

            showAlert("Lỗi", "Không có cơ sở nào được chọn để Sửa.", AlertType.ERROR);
            return;
        }
        String buildingId = TxtField__P1__1.getText().trim();
        String nameFacility = TxtField__P1__2.getText();
        String city_Facility = TxtField__P1__3.getText();
        String district_Facility = TxtField__P1__4.getValue();
        if (district_Facility == null || district_Facility.isEmpty()) {
            showAlert("Lỗi", "Vui lòng chọn quận.", AlertType.ERROR);
            return;
        }
        String address_Facility = TxtField__P1__5.getText();
        int numberOfWorkspace_Facility = 0;

        try {
            numberOfWorkspace_Facility = Integer.parseInt(TxtField__P1__6.getText());
        } catch (NumberFormatException e) {
            showAlert("Lỗi", "Số lượng không gian không hợp lệ.", AlertType.ERROR);
            return;
        }
        if (containsNumber(nameFacility)) {
            showAlert("Lỗi", "Tên cơ sở không được chứa số.", AlertType.ERROR);
            return;
        }
        Facility editedFacility = new Facility();
        editedFacility.setFacilityId(buildingId);
        editedFacility.setNameFacility(nameFacility);
        editedFacility.setCity_Facility(city_Facility);
        editedFacility.setDistrict_Facility(district_Facility);
        editedFacility.setAddress_Facility(address_Facility);
        editedFacility.setNumberOfWorkspace_Facility(numberOfWorkspace_Facility);

        FacilityBUS buildingBUS = new FacilityBUS();

        boolean updateResult = buildingBUS.update(editedFacility);

        if (updateResult) {
            showAlert("Thành Công", "Cập nhật thành công", AlertType.CONFIRMATION);
            resetTextfield();
            updateFacilityList();
        } else {
            showAlert("Thất Bại", "Không thể cập nhật", AlertType.ERROR);
        }
    }

    public void selectDresss() {
        String dress = box_dress.getValue();
        if(dress.equals("Tất Cả")){
            FacilityBUS buildingBUS = new FacilityBUS();
            ArrayList<Facility> searchResult = buildingBUS.getAll();
            buildingsList.addAll(searchResult);
            ObservableList<Facility> observableFacilityList = FXCollections
                    .observableArrayList(searchResult);
            table__view.setItems(observableFacilityList);
        }else {
            FacilityBUS buildingBUS = new FacilityBUS();
            ArrayList<Facility> searchResult = buildingBUS.search(dress, "quận");
            ObservableList<Facility> observableFacilityList = FXCollections
                    .observableArrayList(searchResult);
            table__view.setItems(observableFacilityList);
        }


       
    }

    public void handleseacrhName() {
       String name = seacrch_namepage1.getText();
       if(name.equals("")){
           FacilityBUS buildingBUS = new FacilityBUS();
           ArrayList<Facility> searchResult = buildingBUS.getAll();
           buildingsList.addAll(searchResult);
           ObservableList<Facility> observableFacilityList = FXCollections
                   .observableArrayList(searchResult);
           table__view.setItems(observableFacilityList);
       }else {
           FacilityBUS buildingBUS = new FacilityBUS();
           ArrayList<Facility> searchResult = buildingBUS.search(name, "Tên Tòa Nhà");
           ObservableList<Facility> observableFacilityList = FXCollections.observableArrayList(searchResult);
           table__view.setItems(observableFacilityList);
       }
       
    }

    /////// FacilityManeger///====================
    public void handleAddpage2() {
        String buildingManagerId = TxtField__b1.getText();
        String buildingId = TxtField__b2.getText();
        String lastName = TxtField__b3.getText();
        String firstName = TxtField__b4.getText();
        String phoneNumber = TxtField__b5.getText();
        LocalDate dob = datePickerDOB.getValue();
        String gender = fruitCombo.getValue();
        String citizenIdentityCard = TxtField__b6.getText();
        Float salary = Float.parseFloat(TxtField__b7.getText().replaceAll(",", ""));

        if (buildingManagerId.isEmpty() || buildingId.isEmpty() || lastName.isEmpty() || firstName.isEmpty()
                || phoneNumber.isEmpty() || dob == null || gender == null) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }

        if (lastName.length() > 40 || firstName.length() > 40) {
            showAlert("Lỗi", "Họ và tên không được quá 255 ký tự.", AlertType.ERROR);
            return;
        }

        if (containsNumber(lastName)) {
            showAlert("Lỗi", "Tên  không được chứa số.", AlertType.ERROR);
            return;
        }
        if (containsNumber(firstName)) {
            showAlert("Lỗi", "Tên  không được chứa số.", AlertType.ERROR);
            return;
        }

        DTO.SpaceManager newSpaceManager = new DTO.SpaceManager();
        newSpaceManager.setSpaceManagerId(buildingManagerId);
        newSpaceManager.setFacilityId(buildingId);
        newSpaceManager.setLastName(lastName);
        newSpaceManager.setFirstName(firstName);
        newSpaceManager.setPhoneNumber(phoneNumber);
        newSpaceManager.setDob(dob);
        newSpaceManager.setGender(gender);
        newSpaceManager.setCitizenIdentityCard(citizenIdentityCard);
        newSpaceManager.setSalary(salary);
        SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
        boolean insertResult = buildingManagerBUS.insert(newSpaceManager);

        if (insertResult) {
            showAlert("Thành Công", "Đã Thêm Thành Công", AlertType.CONFIRMATION);
            updateFacilityManeger();
            clearInputFields();

        } else {
            showAlert("Lỗi", "Mã đã tồn tại trong cơ sở dữ liệu.", AlertType.ERROR);
        }
    }

    private void clearInputFields() {
        TxtField__b1.clear();
        TxtField__b2.clear();
        TxtField__b3.clear();
        TxtField__b4.clear();
        TxtField__b5.clear();
        TxtField__b6.clear();
        TxtField__b7.clear();
        datePickerDOB.setValue(null);
        fruitCombo.getSelectionModel().clearSelection();
    }

    public void updateFacilityManeger() {
        SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
        buildingManagersList.clear();
        ArrayList<DTO.SpaceManager> buildings = buildingManagerBUS.getAll();
        buildingManagersList.addAll(buildings);
        ObservableList<DTO.SpaceManager> observableFacilityList = FXCollections.observableArrayList(
                buildingManagersList);
        table__view2.setItems(observableFacilityList);
    }

    public void handleDeletepage2() {

        if (selectedFacilityToDelete1 == null) {

            showAlert("Lỗi", "Không có Quản Lí nào được chọn để xóa.", AlertType.ERROR);
            return;
        }
        if (selectedFacilityToDelete1 == null) {
            System.out.println("Không có cơ sở nào được chọn để xóa.");
            return;
        }
        confirmAndDelete(selectedFacilityToDelete1, "Bạn có chắc chắn muốn xóa quản lí này không?", () -> {
            SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
            boolean deleteResult = buildingManagerBUS.delete(selectedFacilityToDelete1);
            if (deleteResult) {
                showAlert("Thành Công", "Xóa Thành Công", AlertType.CONFIRMATION);
                clearInputFields();
                updateFacilityManeger();
            } else {
                showAlert("Thất Bại", "Không Thể Xóa", AlertType.ERROR);
            }
        });
    }

    public void handleEditFacilityManeger() {
        if (selectedFacilityToDelete1 == null) {

            showAlert("Lỗi", "Không có Quản Lí nào được chọn để sửa.", AlertType.ERROR);
            return;
        }
        
        String buildingManagerId = TxtField__b1.getText();
        String buildingId = TxtField__b2.getText();
        String lastName = TxtField__b3.getText();
        String firstName = TxtField__b4.getText();
        String phoneNumber = TxtField__b5.getText();
        LocalDate dob = datePickerDOB.getValue();
        String gender = fruitCombo.getValue();

        if (buildingManagerId.isEmpty() || buildingId.isEmpty() || lastName.isEmpty() || firstName.isEmpty()
                || phoneNumber.isEmpty() || dob == null || gender == null) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }

        if (lastName.length() > 40 || firstName.length() > 40) {
            showAlert("Lỗi", "Họ và tên không được quá 255 ký tự.", AlertType.ERROR);
            return;
        }

        if (containsNumber(lastName) ) {
            showAlert("Lỗi", "Tên  không được chứa số.", AlertType.ERROR);
            return;
        }
        if (containsNumber(firstName)) {
            showAlert("Lỗi", "Tên  không được chứa số.", AlertType.ERROR);
            return;
        }

        String citizenIdentityCard = TxtField__b6.getText();
        Float salary = Float.parseFloat(TxtField__b7.getText().replaceAll(",", ""));
        SpaceManager buildingManager = new SpaceManager();
        buildingManager.setSpaceManagerId(buildingManagerId);
        buildingManager.setFacilityId(buildingId);
        buildingManager.setLastName(lastName);
        buildingManager.setFirstName(firstName);
        buildingManager.setPhoneNumber(phoneNumber);
        buildingManager.setDob(dob);
        buildingManager.setGender(gender);
        buildingManager.setCitizenIdentityCard(citizenIdentityCard);
        buildingManager.setSalary(salary);
        System.out.println(salary);
        SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
        boolean check = buildingManagerBUS.update(buildingManager);
        if (check) {
            if (check) {
                showAlert("Thành Công", "Cập nhật thành công", AlertType.CONFIRMATION);
                updateFacilityManeger();
                clearInputFields();
            } else {
                showAlert("Thất Bại", "Không thể cập nhật", AlertType.ERROR);
            }
        }
    }

    public void SelectGender() {
        String gender = comboBox__P1__1.getValue();
        if (gender.equals("Tất Cả")) {
            SpaceManagerBUS buildingBUS = new SpaceManagerBUS();
            ArrayList<SpaceManager> searchResult = buildingBUS.getAll();
            buildingManagersList.addAll(searchResult);
            ObservableList<SpaceManager> observableFacilityList = FXCollections
                    .observableArrayList(searchResult);
            table__view2.setItems(observableFacilityList);
        } else {
            SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
            ArrayList<SpaceManager> buildingManagers = buildingManagerBUS.search(gender, "Giới Tính");
            ObservableList<SpaceManager> observableFacilityList = FXCollections
                    .observableArrayList(buildingManagers);
            table__view2.setItems(observableFacilityList);
        }
  
    }

    public void handleSearch() {
        String name = TxtField__P1__search.getText();
      SpaceManagerBUS buildingManager = new SpaceManagerBUS();
      ArrayList<SpaceManager> buildingManagers = buildingManager.search(name,"Tìm Theo Ten");
        ObservableList<SpaceManager> observableFacilityList = FXCollections
                .observableArrayList(buildingManagers);
        table__view2.setItems(observableFacilityList);
    }

    /// ReanialReport///////==========

   public void handleAddReport() {

       String financialReportID = TxtField__r1.getText();
       String facilityID = TxtField__r2.getText();
       String spaceManagerID = TxtField__r4.getText();
       LocalDate date = Date_page3.getValue();
       FinancialReportBUS reportBUS = new FinancialReportBUS();
       Month month = date.getMonth();
       int year = date.getYear();
       Float revenue = (reportBUS.calculateMonthlyRevenueForFacility(facilityID, month, year));
       String revenueStr = String.valueOf(revenue);
       String revenueWithoutComma = revenueStr.replaceAll(",", "");
       Float doanhthu = Float.parseFloat(revenueWithoutComma);
       System.out.println(doanhthu);
     
       Float monthlyOpex = Float.parseFloat(TxtField__r3.getText().replaceAll(",", ""));
       

       Float LoiNhuan = reportBUS.LoiNhuan(facilityID, month, year, monthlyOpex);
       String LoiNhuan1 = String.valueOf(LoiNhuan);
       String LoiNhuan2 = LoiNhuan1.replaceAll(",", "");
       Float LoiNhuan3 = Float.parseFloat(LoiNhuan2);

       System.out.println(LoiNhuan3);


       FinancialReport newFinancialReport = new FinancialReport();
       newFinancialReport.setFinancialReportID(financialReportID);
       newFinancialReport.setFacilityID(facilityID);
       newFinancialReport.setSpaceManagerID(spaceManagerID);
       newFinancialReport.setDate(date);
       newFinancialReport.setMonthlyRevenue(doanhthu);
       newFinancialReport.setMonthlyOpex(monthlyOpex);
       newFinancialReport.setMonthlyProfit(LoiNhuan3);

       FinancialReportBUS financialReportBUS = new FinancialReportBUS();
       boolean check = financialReportBUS.add(newFinancialReport);
       if (check) {
           showAlert("Thành Công", "Đã Thêm Thành Công", AlertType.CONFIRMATION);
           updateFianReport();
           clearFildReport();
       } else {
           showAlert("Thất Bai", "Thêm Thất Bại", AlertType.ERROR);
       }

    }

    public void updateFianReport() {
        FinancialReportBUS financialReportBUS = new FinancialReportBUS();

        financialReportsList.clear();
        ArrayList<FinancialReport> financialReports = financialReportBUS.getAll();
        financialReportsList.addAll(financialReports);
        ObservableList<FinancialReport> financialReports2 = FXCollections.observableArrayList(
                financialReportsList);
        table__view3.setItems(financialReports2);
    }

    public void handleDeleReport() {
        if (selecFinancialReport == null) {

            showAlert("Lỗi", "Không có báo cáo nào được chọn để xóa.", AlertType.ERROR);
            return;
        }

        FinancialReportBUS financialReportBUS = new FinancialReportBUS();
        confirmAndDelete(selecFinancialReport, "Bạn có chắc chắn muốn xóa báo cáo này không?", () -> {
            boolean check = financialReportBUS.delete(selecFinancialReport);
            if (check) {
                showAlert("Thành Công", "Xóa Thành Công", AlertType.CONFIRMATION);
                updateFianReport();
                clearFildReport();
            } else {
                showAlert("Thất Bại", "Xóa Thất Bại", AlertType.ERROR);
            }
        });
    }
    
    private boolean isValidNumber(String input) {

        for (char c : input.toCharArray()) {
            if (!Character.isDigit(c) && c != '.' && c != '-') {
                return false; 
            }
        }
        return true; 
    }

    public void handEditReport() {
        if (selecFinancialReport == null) {

            showAlert("Lỗi", "Không có báo cáo nào được chọn để sửa.", AlertType.ERROR);
            return;
        }

        String financialReportID = TxtField__r1.getText();
        String facilityID = TxtField__r2.getText();
        String spaceManagerID = TxtField__r4.getText();
        LocalDate date = Date_page3.getValue();
        FinancialReportBUS reportBUS = new FinancialReportBUS();
        Month month = date.getMonth();
        int year = date.getYear();
        Float revenue = (reportBUS.calculateMonthlyRevenueForFacility(facilityID, month, year));
        String revenueStr = String.valueOf(revenue);
        String revenueWithoutComma = revenueStr.replaceAll(",", "");
        Float doanhthu = Float.parseFloat(revenueWithoutComma);
        System.out.println(doanhthu);

        Float monthlyOpex = Float.parseFloat(TxtField__r3.getText().replaceAll(",", ""));

        Float LoiNhuan = reportBUS.LoiNhuan(facilityID, month, year, monthlyOpex);
        String LoiNhuan1 = String.valueOf(LoiNhuan);
        String LoiNhuan2 = LoiNhuan1.replaceAll(",", "");
        Float LoiNhuan3 = Float.parseFloat(LoiNhuan2);

        System.out.println(LoiNhuan3);

        FinancialReport newFinancialReport = new FinancialReport();
        newFinancialReport.setFinancialReportID(financialReportID);
        newFinancialReport.setFacilityID(facilityID);
        newFinancialReport.setSpaceManagerID(spaceManagerID);
        newFinancialReport.setDate(date);
        newFinancialReport.setMonthlyRevenue(doanhthu);
        newFinancialReport.setMonthlyOpex(monthlyOpex);
        newFinancialReport.setMonthlyProfit(LoiNhuan3);

        FinancialReportBUS financialReportBUS = new FinancialReportBUS();
        boolean check = financialReportBUS.update(newFinancialReport);
        if (check) {
            showAlert("Thành Công", "Đã sửa Thành Công", AlertType.CONFIRMATION);
            updateFianReport();
            clearFildReport();
        } else {
            showAlert("Thất Bai", "sửa Thất Bại", AlertType.ERROR);
        }

    }

    private void clearFildReport() {
        TxtField__r1.clear();
        TxtField__r2.clear();
        TxtField__r3.clear();
        TxtField__r4.clear();
        TxtField__r5.clear();
        TxtField__r6.clear();
        TxtField__b7.clear();
        Date_page3.setValue(null);

    }

    public void searchDaypage3() {
        LocalDate dateFirst = date1.getValue();
        LocalDate dateLast = date2.getValue();
       FinancialReportBUS financialReportBUS= new FinancialReportBUS();
        ArrayList<FinancialReport> financialReports = financialReportBUS.search(dateFirst, dateLast, "Tìm Theo Ngày");
        ObservableList<FinancialReport> observableFacilityList = FXCollections
                .observableArrayList(financialReports);
        table__view3.setItems(observableFacilityList);
    }

    public void resetDay() {

        FinancialReportBUS financialReportBUS = new FinancialReportBUS();
        financialReportsList.clear();
        ArrayList<FinancialReport> financialReports = financialReportBUS.getAll();
        financialReportsList.addAll(financialReports);
        ObservableList<FinancialReport> observableList = FXCollections
                .observableArrayList(financialReportsList);
        table__view3.setItems(observableList);
    }

    public void logOut(ActionEvent actionEvent) throws IOException {
        Stage primaryStage = Boss.getBossStage();
        if (primaryStage == null){
            primaryStage = main.getInstance().getPrimaryStage();
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("login-view.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
