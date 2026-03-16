package com.innospace.app;

import BUS.*;
import DTO.*;
import DTO.SpaceManager;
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
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.sql.*;
import java.util.Date;

public class SpaceManagerController implements Initializable {
    private static SpaceManagerController instance;
    public ImageView exportPDF;


    public static SpaceManagerController getInstance() {
        if (instance == null) {
            instance = new SpaceManagerController();
        }
        return instance;
    }

    private static String ID;

    public void setID(String ID) {
        SpaceManagerController.ID = ID;
    }

    public String getID() {
        return ID;
    }
    //

    public TextField TxtField__P1__search = new TextField();
    public Label txtField__P1__1;
    public TextField TxtField__P2__search = new TextField();
    public TextField TxtField__P4__search = new TextField();
    public Button bnt__P1__search;
    public TextField TxtField__P3__search = new TextField();

    @FXML
    private Button bnt__P1__add;

    private volatile boolean stop = false;
    private volatile Thread thread;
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
        loadPage("SpaceManager-view-Page1");
    }

    @FXML
    private void page2(MouseEvent event) throws IOException {
        loadPage("SpaceManager-view-Page2");
    }

    @FXML
    private void page3(MouseEvent event) throws IOException {
        loadPage("SpaceManager-view-Page3");
    }

    @FXML
    private void page4(MouseEvent event) throws IOException {
        loadPage("SpaceManager-view-Page4");
    }

    @FXML
    private void page5(MouseEvent event) throws IOException {
        loadPage("SpaceManager-view-Page5");
    }

    @FXML
    private void page6(MouseEvent event) throws IOException {
        loadPage("SpaceManager-view-Page6");
    }

    @FXML
    private void page7(MouseEvent event) throws IOException {
        loadPage("SpaceManager-view-Page7");
    }

    @FXML
    private Label time, numberOfFacilitys;
    @FXML
    private PieChart pieChart;
    @FXML
    private BarChart<String, Number> barChart;
    private ObservableList<SpaceManager> buildingManagerList;

    private void loadPage(String page) throws IOException {
        stop = true;
        Parent root = null;
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(page + ".fxml")));
        bp.setCenter(root);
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
    }
    @FXML
    private ImageView importButton = new ImageView();
    @FXML
    void importExcel(MouseEvent event) {
        FileChooser fileChooser = new FileChooser();

        // Thiết lập tiêu đề của cửa sổ File Chooser
        fileChooser.setTitle("Chọn file Excel");

        // Thiết lập bộ lọc để chỉ chấp nhận các file Excel
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Excel files (*.xlsx, *.xls)", "*.xlsx", "*.xls");
        fileChooser.getExtensionFilters().add(extFilter);

        // Hiển thị File Chooser và lấy file được chọn
        File selectedFile = fileChooser.showOpenDialog(importButton.getScene().getWindow());

        if (selectedFile != null) {
            // Xử lý file đã chọn ở đây
            String filePath = selectedFile.getAbsolutePath();
            System.out.println("File đã chọn: " + filePath);
            EquipmentBUS fb = new EquipmentBUS();
            fb.importExcel(filePath);
        } else {
            // Người dùng đã hủy bỏ việc chọn file
            System.out.println("Không có file nào được chọn.");
        }

    }

    @FXML
    public void setExportPDF(MouseEvent event){
        System.out.println("hi");
        if (!maPhieuDVField.getText().isEmpty()){
            DirectoryChooser directoryChooser = new DirectoryChooser();
            directoryChooser.setTitle("Chọn thư mục lưu file");
            Stage primaryStage = new Stage();
            // Hiển thị cửa sổ thư mục và lấy thư mục được chọn
            File selectedDirectory = directoryChooser.showDialog(primaryStage);

            if (selectedDirectory != null) {
                ServiceTicketBUS.getInstance().exportDPF(selectedDirectory.getAbsolutePath(), maPhieuDVField.getText());
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Thông báo");
                alert.setHeaderText(null);
                alert.setContentText("Xuất phiếu thành công.");

                // Hiển thị cửa sổ thông báo và chờ người dùng đóng
                alert.showAndWait();
            }
        }else{
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Lỗi");
            alert.setHeaderText(null);
            alert.setContentText("Vui lòng nhập mã phiếu.");

            // Hiển thị cửa sổ thông báo và chờ người dùng đóng
            alert.showAndWait();
        }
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

    private void updatePieChart() {
        if (pieChart == null) {
            return;
        }
        try {
            FacilityBUS buildingBUS = new FacilityBUS();
            ArrayList<Facility> buildings = buildingBUS.getAll();
            HashMap<String, Integer> cityCounts = new HashMap<>();
            for (Facility building : buildings) {
                String city = building.getCity_Facility();
                cityCounts.put(city, cityCounts.getOrDefault(city, 0) + 1);
            }
            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
            for (String city : cityCounts.keySet()) {
                int count = cityCounts.get(city);
                pieChartData.add(new PieChart.Data(city + " (" + count + ")", count));
            }
            pieChart.setData(pieChartData);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void drawBarChart() {
        if (barChart == null) {
            return;
        }

        try {
            int[][] genderAgeCount = new int[100][2];

            SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
            ArrayList<SpaceManager> buildingManagers = buildingManagerBUS.getAll();

            LocalDate currentDate = LocalDate.now();

            // Duyệt qua danh sách người quản lý cơ sở và tính độ tuổi của mỗi người quản
            // lý
            for (SpaceManager buildingManager : buildingManagers) {
                LocalDate managersDOB = buildingManager.getDob();
                Period calculate = Period.between(managersDOB, currentDate);
                int managersAge = calculate.getYears();

                // Xác định giới tính của người quản lý (0 là nam, 1 là nữ)
                int genderIndex = buildingManager.getGender().equals("Nam") ? 0 : 1;

                // Cập nhật mảng hai chiều
                genderAgeCount[managersAge][genderIndex]++;
            }

            // Xóa các dữ liệu cũ trong biểu đồ
            barChart.getData().clear();

            // Thêm dữ liệu mới vào biểu đồ
            XYChart.Series<String, Number> maleSeries = new XYChart.Series<>();
            maleSeries.setName("Nam");
            XYChart.Series<String, Number> femaleSeries = new XYChart.Series<>();
            femaleSeries.setName("Nữ");

            for (int i = genderAgeCount.length - 1; i >= 0; i--) {
                if (genderAgeCount[i][0] > 0) {
                    maleSeries.getData().add(new XYChart.Data<>(String.valueOf(currentDate.getYear() - i), i));
                }
                if (genderAgeCount[i][1] > 0) {
                    femaleSeries.getData().add(new XYChart.Data<>(String.valueOf(currentDate.getYear() - i), i));
                }
            }

            barChart.getData().addAll(maleSeries, femaleSeries);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private Label Regex__P1__1 = new Label();

    @FXML
    private Label Regex__P1__2 = new Label();

    @FXML
    private TextField TxtField__P1__1 = new TextField();

    @FXML
    private TextField TxtField__P1__2 = new TextField();

    @FXML
    private TextField TxtField__P1__3 = new TextField();

    @FXML
    private TextField TxtField__P1__4 = new TextField();

    @FXML
    private TextField TxtField__P1__5 = new TextField();

    @FXML
    private Button bnt__P1__1;

    @FXML
    private Button bnt__P1__delete;

    @FXML
    private Button bnt__P1__update;

    @FXML
    private ComboBox<String> comboBox__P1__1 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P1__2 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P1__3 = new ComboBox<>();

    @FXML
    private TableColumn<Workspace, String> dienTichTable = new TableColumn<>();

    @FXML
    private TableColumn<Workspace, String> maCanHoTable = new TableColumn<>();

    @FXML
    private TableColumn<Workspace, String> maToaNhaTable = new TableColumn<>();

    @FXML
    private TableColumn<Workspace, String> noiThatTable = new TableColumn<>();

    @FXML
    private TableColumn<Workspace, Integer> soPhongNguTable = new TableColumn<>();

    @FXML
    private TableColumn<Workspace, String> soPhongTable = new TableColumn<>();

    @FXML
    private TableColumn<Workspace, Integer> soPhongTamTable = new TableColumn<>();

    public boolean isInteger(String str) {
        if (str == null) {
            return false;
        }
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

    public boolean isString(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return !str.matches(".*\\d.*");
    }


    @FXML
    private TableColumn<Workspace,String> trangthai = new TableColumn<>();

    @FXML
    private TableView<Workspace> table__P1__1 = new TableView<>();

    private ObservableList<Workspace> apartmentObservableList;

    public ObservableList<Workspace> getWorkspaceList() {
        ObservableList<Workspace> apartmentObservableList = FXCollections.observableArrayList();
        SpaceManagerBUS buildingManagerBUS = new SpaceManagerBUS();
        List<SpaceManager> buildingManagerList = buildingManagerBUS.getAll();
        for (SpaceManager buildingManager : buildingManagerList) {
            if (buildingManager.getSpaceManagerId().equals(ID)) {
                WorkspaceBUS apartmentBUS = new WorkspaceBUS();
                List<Workspace> apartments = apartmentBUS.getWorkspaceByFacilityID(buildingManager.getFacilityId());
                apartmentObservableList.addAll(apartments);
                break;
            }
        }

        return apartmentObservableList;
    }

    @FXML
    private void exportExcel(){
//        MonthlyRentBillBUS.getInstance().XuatExcelPhieuThang()
        if (!TxtField__P3__1.getText().isEmpty()){
            DirectoryChooser directoryChooser = new DirectoryChooser();
            directoryChooser.setTitle("Chọn thư mục lưu file");
            Stage primaryStage = new Stage();
            // Hiển thị cửa sổ thư mục và lấy thư mục được chọn
            File selectedDirectory = directoryChooser.showDialog(primaryStage);

            if (selectedDirectory != null) {
                MonthlyRentBillBUS.getInstance().XuatExcelPhieuThang(TxtField__P3__1.getText(), selectedDirectory.getAbsolutePath());
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Thông báo");
                alert.setHeaderText(null);
                alert.setContentText("Xuất phiếu thành công.");

                // Hiển thị cửa sổ thông báo và chờ người dùng đóng
                alert.showAndWait();
            }
        }else{
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Lỗi");
            alert.setHeaderText(null);
            alert.setContentText("Vui lòng nhập mã phiếu thu.");

            // Hiển thị cửa sổ thông báo và chờ người dùng đóng
            alert.showAndWait();
        }

    }

    private void refreshFormWorkspace() {
        TxtField__P1__1.setText("");
        TxtField__P1__2.setText("");
        TxtField__P1__3.setText("");
        TxtField__P1__4.setText("");
        TxtField__P1__5.setText("");
        comboBox__P1__3.getSelectionModel().clearSelection();
        Regex__P1__1.setText("");
        Regex__P1__2.setText("");
    }

    private void initWorkspace() {
        maCanHoTable.setCellValueFactory(new PropertyValueFactory<>("workspaceID"));
        maToaNhaTable.setCellValueFactory(new PropertyValueFactory<>("facilityID"));
        soPhongTable.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        dienTichTable.setCellValueFactory(new PropertyValueFactory<>("area"));
        soPhongNguTable.setCellValueFactory(new PropertyValueFactory<>("bedrooms"));
        soPhongTamTable.setCellValueFactory(new PropertyValueFactory<>("bathrooms"));
        noiThatTable.setCellValueFactory(new PropertyValueFactory<>("equipment"));
        trangthai.setCellValueFactory(new PropertyValueFactory<>("status"));
        apartmentObservableList = getWorkspaceList();
        table__P1__1.setItems(apartmentObservableList);
    }

    @FXML
    void showWorkspace(MouseEvent event) {
        Workspace selectedWorkspace = table__P1__1.getSelectionModel().getSelectedItem();
        TxtField__P1__1.setText(selectedWorkspace.getWorkspaceID());
        TxtField__P1__2.setText(selectedWorkspace.getRoomNumber());
        TxtField__P1__3.setText(String.valueOf(selectedWorkspace.getArea()));
        TxtField__P1__4.setText(String.valueOf(selectedWorkspace.getBedrooms()));
        TxtField__P1__5.setText(String.valueOf(selectedWorkspace.getBathrooms()));
        comboBox__P1__3.setValue(selectedWorkspace.getEquipment());
        Regex__P1__1.setText("");
        Regex__P1__2.setText("");
    }

    @FXML
    void suaCanHo(MouseEvent event) {
        Workspace selectedWorkspace = table__P1__1.getSelectionModel().getSelectedItem();
        if (!isInteger(TxtField__P1__4.getText())){
            Regex__P1__1.setText("Only number");
        }
        if (!isInteger(TxtField__P1__5.getText())){
            Regex__P1__2.setText("Only number");
        }
        if (!isInteger(TxtField__P1__4.getText())||!isInteger(TxtField__P1__5.getText())){
            return;
        }
        selectedWorkspace.setWorkspaceID(TxtField__P1__1.getText());

        SpaceManagerBUS bus = new SpaceManagerBUS();
        List<SpaceManager> buildingManagers = bus.getAll();

        for (SpaceManager buildingManager : buildingManagers) {
            if (ID.equals(buildingManager.getSpaceManagerId())) {
                selectedWorkspace.setFacilityID(buildingManager.getFacilityId());
                break;
            }
        }
        selectedWorkspace.setRoomNumber(TxtField__P1__2.getText());
        selectedWorkspace.setArea(Double.parseDouble(TxtField__P1__3.getText()));
        selectedWorkspace.setBedrooms(Integer.parseInt(TxtField__P1__4.getText()));
        selectedWorkspace.setBathrooms(Integer.parseInt(TxtField__P1__5.getText()));
        selectedWorkspace.setEquipment(comboBox__P1__3.getSelectionModel().getSelectedItem());
        WorkspaceBUS apartmentBUS = new WorkspaceBUS();
        boolean updateSuccess = apartmentBUS.update(selectedWorkspace);
        if (updateSuccess) {
            int selectedIndex = table__P1__1.getSelectionModel().getSelectedIndex();
            apartmentObservableList.set(selectedIndex, selectedWorkspace);
            table__P1__1.refresh();
            refreshFormWorkspace();
        } else {
            System.err.println("Không thể cập nhật không gian trong cơ sở dữ liệu.");
        }
    }

    @FXML
    void themCanHo(MouseEvent event) {
        try {
            if (!isInteger(TxtField__P1__4.getText())){
                Regex__P1__1.setText("phải là số");
            }
            if (!isInteger(TxtField__P1__5.getText())){
                Regex__P1__2.setText("phải là số");
            }
            if (!isInteger(TxtField__P1__4.getText())||!isInteger(TxtField__P1__5.getText())){
                return;
            }
            Workspace newWorkspace = new Workspace();
            SpaceManagerBUS bus = new SpaceManagerBUS();
            List<SpaceManager> buildingManagers = bus.getAll();

            for (SpaceManager buildingManager : buildingManagers) {
                if (ID.equals(buildingManager.getSpaceManagerId())) {
                    newWorkspace.setFacilityID(buildingManager.getFacilityId());
                }
            }
            newWorkspace.setWorkspaceID(TxtField__P1__1.getText());
            newWorkspace.setRoomNumber(TxtField__P1__2.getText());
            newWorkspace.setArea(Double.parseDouble(TxtField__P1__3.getText()));
            newWorkspace.setBedrooms(Integer.parseInt(TxtField__P1__4.getText()));
            newWorkspace.setBathrooms(Integer.parseInt(TxtField__P1__5.getText()));
            newWorkspace.setEquipment(comboBox__P1__3.getSelectionModel().getSelectedItem());
            newWorkspace.setStatus("Chưa được thuê");

            WorkspaceBUS apartmentBUS = new WorkspaceBUS();
            apartmentBUS.add(newWorkspace);

            apartmentObservableList.add(newWorkspace);
            refreshFormWorkspace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void xoaCanHo(MouseEvent event) {
        Workspace selectedWorkspace = table__P1__1.getSelectionModel().getSelectedItem();
        if (selectedWorkspace != null) {
            WorkspaceBUS apartmentBUS = new WorkspaceBUS();
            boolean deleteSuccess = apartmentBUS.delete(selectedWorkspace);
            if (deleteSuccess) {
                apartmentObservableList.remove(selectedWorkspace);
                table__P1__1.refresh();
                refreshFormWorkspace();
            } else {
                System.err.println("Không thể xóa không gian từ cơ sở dữ liệu.");
            }
        }
    }

    @FXML
    void timCanHo(KeyEvent event) {
        WorkspaceBUS apartmentBUS = new WorkspaceBUS();
        ArrayList<Workspace> apartments = apartmentBUS.searchWorkspaces(TxtField__P1__search.getText(), this.ID);
        ObservableList<Workspace> apartmentSearch = FXCollections.observableArrayList(apartments);
        apartmentObservableList.setAll(apartmentSearch);
    }

    //cu dan

    @FXML
    private TextField TxtField__P2_1__1 = new TextField();

    @FXML
    private TextField TxtField__P2_1__2 = new TextField();

    @FXML
    private TextField TxtField__P2_1__3 = new TextField();

    @FXML
    private TextField TxtField__P2_1__4 = new TextField();

    @FXML
    private DatePicker TxtField__P2_1__41 = new DatePicker();

    @FXML
    private TextField TxtField__P2_1__5 = new TextField();

    @FXML
    private TextField TxtField__P2_1__51 = new TextField();

    @FXML
    private TextField TxtField__P2_1__search = new TextField();

    @FXML
    private TextField TxtField__P2__1 = new TextField();

    @FXML
    private TextField TxtField__P2__2 = new TextField();

    @FXML
    private TextField TxtField__P2__3 = new TextField();

    @FXML
    private TextField TxtField__P2__4 = new TextField();

    @FXML
    private DatePicker TxtField__P2__5 = new DatePicker();

    @FXML
    private TextField TxtField__P2__51 = new TextField();

    @FXML
    private Button bnt__P2_1__1;

    @FXML
    private Button bnt__P2_1__add;

    @FXML
    private Button bnt__P2_1__delete;

    @FXML
    private Button bnt__P2_1__update;

    @FXML
    private Button bnt__P2__1;

    @FXML
    private Button bnt__P2__add;

    @FXML
    private Button bnt__P2__delete;

    @FXML
    private Button bnt__P2__update;

    @FXML
    private TableColumn<CoUser, String> cCCDCuDanTable = new TableColumn<>();

    @FXML
    private TableColumn<Member, String> cCCDTable = new TableColumn<>();

    @FXML
    private ComboBox<String> comboBox__P2_1__1 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P2_1__2 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P2_1__3 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P2__1 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P2__2 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P2__3 = new ComboBox<>();

    @FXML
    private TableColumn<CoUser, String> gioiTinhCuDanTable = new TableColumn<>();

    @FXML
    private TableColumn<Member, String> gioiTinhKhachHangTable = new TableColumn<>();

    @FXML
    private TableColumn<CoUser, String> hoCuDanTable = new TableColumn<>();

    @FXML
    private TableColumn<Member, String> hoKhachHangTable = new TableColumn<>();

    @FXML
    private TableColumn<CoUser, String> maCuDanTable = new TableColumn<>();

    @FXML
    private TableColumn<Member, String> maKhachHangTable_1 = new TableColumn<>();

    @FXML
    private TableColumn<CoUser, String> maKhachHangTable_2 = new TableColumn<>();

    @FXML
    private TableColumn<CoUser, String> ngaySinhCuDanTable = new TableColumn<>();

    @FXML
    private TableColumn<Member, String> ngaySinhKhachHangTable = new TableColumn<>();

    @FXML
    private TableColumn<CoUser, String> soDienThoaiCuDanTable = new TableColumn<>();

    @FXML
    private TableColumn<Member, String> soDienThoaiKhachHangTable = new TableColumn<>();

    @FXML
    private TableView<CoUser> table__P2_1__1 = new TableView<>();

    @FXML
    private TableView<Member> table__P2__1 = new TableView<>();

    @FXML
    private TableColumn<CoUser, String> tenCuDanTable = new TableColumn<>();

    @FXML
    private TableColumn<Member, String> tenKhachHangTable = new TableColumn<>();

    @FXML
    private Label Regex__P2__1 = new Label();

    @FXML
    private Label Regex__P2__2 = new Label();

    @FXML
    private Label Regex__P2__3 = new Label();

    @FXML
    private Label Regex__P2__4 = new Label();

    private ObservableList<Member> tenantObservableList;

    public ObservableList<Member> getMemberObservableList() {
        ObservableList<Member> tenantObservableLists = FXCollections.observableArrayList();
        MemberBUS tenantBUS = new MemberBUS();
        List<Member> tenants = tenantBUS.getMemberWithFacilityID(this.ID);
        tenantObservableLists.addAll(tenants);
        return tenantObservableLists;
    }

    private ObservableList<CoUser> cohabitantObservableList;;

    public ObservableList<CoUser> getCoUserObservableList() {
        ObservableList<CoUser> cohabitantObservableLists = FXCollections.observableArrayList();
        MemberBUS tenantBUS = new MemberBUS();
        CoUserBUS cohabitantBUS = new CoUserBUS();
        List<Member> tenants = tenantBUS.getMemberWithFacilityID(this.ID);
        for (Member tenant : tenants) {
            List<CoUser> cohabitants = cohabitantBUS.getCoUsersWithMemberId(tenant.getMemberID());
            cohabitantObservableLists.addAll(cohabitants);
        }

        return cohabitantObservableLists;
    }

    public void initMember() {
        maKhachHangTable_1.setCellValueFactory(new PropertyValueFactory<>("memberID"));
        hoKhachHangTable.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        tenKhachHangTable.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        soDienThoaiKhachHangTable.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        ngaySinhKhachHangTable.setCellValueFactory(new PropertyValueFactory<>("dateOfBirthDay"));
        gioiTinhKhachHangTable.setCellValueFactory(new PropertyValueFactory<>("gender"));
        cCCDTable.setCellValueFactory(new PropertyValueFactory<>("citizenIdentityCard"));

        tenantObservableList = getMemberObservableList();
        table__P2__1.setItems(tenantObservableList);
    }

    public void initCoUser() {
        maCuDanTable.setCellValueFactory(new PropertyValueFactory<>("coUserID"));
        maKhachHangTable_2.setCellValueFactory(new PropertyValueFactory<>("memberID"));
        hoCuDanTable.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        tenCuDanTable.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        soDienThoaiCuDanTable.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        gioiTinhCuDanTable.setCellValueFactory(new PropertyValueFactory<>("gender"));
        ngaySinhCuDanTable.setCellValueFactory(new PropertyValueFactory<>("dateOfBirthDay"));
        cCCDCuDanTable.setCellValueFactory(new PropertyValueFactory<>("citizenIdentityCard"));

        cohabitantObservableList = getCoUserObservableList();
        table__P2_1__1.setItems(cohabitantObservableList);
    }

    public void refreshFormCoUser() {
        TxtField__P2_1__1.setText("");
        TxtField__P2_1__2.setText("");
        TxtField__P2_1__3.setText("");
        TxtField__P2_1__4.setText("");
        TxtField__P2_1__5.setText("");
        TxtField__P2_1__41.setValue(null);
        TxtField__P2_1__51.setText("");
        comboBox__P2_1__3.getSelectionModel().clearSelection();
    }

    public void refreshFormMember() {
        TxtField__P2__1.setText("");
        TxtField__P2__2.setText("");
        TxtField__P2__3.setText("");
        TxtField__P2__4.setText("");
        TxtField__P2__5.setValue(null);
        TxtField__P2__51.setText("");
        comboBox__P2__3.getSelectionModel().clearSelection();
    }

    @FXML
    void showMember(MouseEvent event) {
        Member selectedMember = table__P2__1.getSelectionModel().getSelectedItem();
        TxtField__P2__1.setText(selectedMember.getMemberID());
        TxtField__P2__2.setText(selectedMember.getFirstName());
        TxtField__P2__3.setText(selectedMember.getLastName());
        TxtField__P2__4.setText(selectedMember.getPhoneNumber());
        TxtField__P2__5.setValue(selectedMember.getDateOfBirthDay());
        comboBox__P2__3.setValue(selectedMember.getGender());
        TxtField__P2__51.setText(selectedMember.getCitizenIdentityCard());
        Regex__P2__1.setText("");
        Regex__P2__2.setText("");
    }

    @FXML
    void showCoUser(MouseEvent event) {
        CoUser selectedCoUser = table__P2_1__1.getSelectionModel().getSelectedItem();
        TxtField__P2_1__1.setText(selectedCoUser.getCoUserID());
        TxtField__P2_1__2.setText(selectedCoUser.getMemberID());
        TxtField__P2_1__3.setText(selectedCoUser.getFirstName());
        TxtField__P2_1__4.setText(selectedCoUser.getLastName());
        TxtField__P2_1__5.setText(selectedCoUser.getPhoneNumber());
        comboBox__P2_1__3.setValue(selectedCoUser.getGender());
        TxtField__P2_1__41.setValue(selectedCoUser.getDateOfBirthDay());
        TxtField__P2_1__51.setText(selectedCoUser.getCitizenIdentityCard());
    }

    @FXML
    void suaCuDan(ActionEvent event) {
        CoUser selectedCoUser = table__P2_1__1.getSelectionModel().getSelectedItem();
        selectedCoUser.setCoUserID(TxtField__P2_1__1.getText());
        selectedCoUser.setMemberID(TxtField__P2_1__2.getText());
        selectedCoUser.setFirstName(TxtField__P2_1__3.getText());
        selectedCoUser.setLastName(TxtField__P2_1__4.getText());
        selectedCoUser.setPhoneNumber(TxtField__P2_1__5.getText());
        selectedCoUser.setDateOfBirthDay(TxtField__P2_1__41.getValue());
        selectedCoUser.setGender(comboBox__P2_1__3.getSelectionModel().getSelectedItem());
        selectedCoUser.setCitizenIdentityCard(TxtField__P2_1__51.getText());
        CoUserBUS cohabitantBUS = new CoUserBUS();
        boolean updateSuccess = cohabitantBUS.update(selectedCoUser);
        if (updateSuccess) {
            int selectedIndex = table__P2_1__1.getSelectionModel().getSelectedIndex();
            cohabitantObservableList.set(selectedIndex, selectedCoUser);
            table__P2_1__1.refresh();
            refreshFormCoUser();
        } else {
            System.err.println("Không thể cập nhật không gian trong cơ sở dữ liệu.");
        }
    }

    @FXML
    void suaKhachHang(ActionEvent event) {
        if (TxtField__P2__2.getText().equals("")){
            Regex__P2__1.setText("Họ không được bỏ trống");
        } else if (!isString(TxtField__P2__2.getText())) {
            Regex__P2__1.setText("Họ không được chứa số");
        }
        if (TxtField__P2__2.getText().equals("")){
            Regex__P2__2.setText("Tên không được bỏ trống");
        } else if (!isString(TxtField__P2__2.getText())){
            Regex__P2__2.setText("Tên không được chứa số");
        }

        if (TxtField__P2__2.getText().equals("")||TxtField__P2__2.getText().equals("")||!isString(TxtField__P2__2.getText())||!isString(TxtField__P2__2.getText())){
            return;
        }
        Member selectedMember = table__P2__1.getSelectionModel().getSelectedItem();
        selectedMember.setMemberID(TxtField__P2__1.getText());
        selectedMember.setFirstName(TxtField__P2__2.getText());
        selectedMember.setLastName(TxtField__P2__3.getText());
        selectedMember.setPhoneNumber(TxtField__P2__4.getText());
        selectedMember.setDateOfBirthDay(TxtField__P2__5.getValue());
        selectedMember.setGender(comboBox__P2__3.getSelectionModel().getSelectedItem());
        selectedMember.setCitizenIdentityCard(TxtField__P2__51.getText());
        MemberBUS tenantBUS = new MemberBUS();
        boolean updateSuccess = tenantBUS.update(selectedMember);
        if (updateSuccess) {
            int selectedIndex = table__P2__1.getSelectionModel().getSelectedIndex();
            tenantObservableList.set(selectedIndex, selectedMember);
            table__P2__1.refresh();
            refreshFormMember();
        } else {
            System.err.println("Không thể cập nhật không gian trong cơ sở dữ liệu.");
        }
    }

    @FXML
    void themCuDan(ActionEvent event) {
        try {
            CoUser cohabitant = new CoUser();
            cohabitant.setCoUserID(TxtField__P2_1__1.getText());
            cohabitant.setMemberID(TxtField__P2_1__2.getText());
            cohabitant.setFirstName(TxtField__P2_1__3.getText());
            cohabitant.setLastName(TxtField__P2_1__4.getText());
            cohabitant.setPhoneNumber(TxtField__P2_1__5.getText());
            cohabitant.setDateOfBirthDay(TxtField__P2_1__41.getValue());
            cohabitant.setGender(comboBox__P2_1__3.getSelectionModel().getSelectedItem());
            cohabitant.setCitizenIdentityCard(TxtField__P2_1__51.getText());

            CoUserBUS cohabitantBUS = new CoUserBUS();
            cohabitantBUS.add(cohabitant);

            cohabitantObservableList.add(cohabitant);
            refreshFormCoUser();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void themKhachHang(ActionEvent event) {
        try {
            if (TxtField__P2__2.getText().equals("")){
                Regex__P2__1.setText("Họ không được bỏ trống");
            } else if (!isString(TxtField__P2__2.getText())) {
                Regex__P2__1.setText("Họ không được chứa số");
            }
            if (TxtField__P2__2.getText().equals("")){
                Regex__P2__2.setText("Tên không được bỏ trống");
            } else if (!isString(TxtField__P2__2.getText())){
                Regex__P2__2.setText("Tên không được chứa số");
            }

            if (TxtField__P2__2.getText().equals("")||TxtField__P2__2.getText().equals("")||!isString(TxtField__P2__2.getText())||!isString(TxtField__P2__2.getText())){
                return;
            }
            Member tenant = new Member();
            tenant.setMemberID(TxtField__P2__1.getText());
            tenant.setFirstName(TxtField__P2__2.getText());
            tenant.setLastName(TxtField__P2__3.getText());
            tenant.setPhoneNumber(TxtField__P2__4.getText());
            tenant.setDateOfBirthDay(TxtField__P2__5.getValue());
            tenant.setGender(comboBox__P2__3.getSelectionModel().getSelectedItem());
            tenant.setCitizenIdentityCard(TxtField__P2__51.getText());

            MemberBUS tenantBUS = new MemberBUS();
            tenantBUS.add(tenant);

            tenantObservableList.add(tenant);
            refreshFormMember();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void xoaCuDan(ActionEvent event) {
        CoUser selectedCohatitant = table__P2_1__1.getSelectionModel().getSelectedItem();
        if (selectedCohatitant != null) {
            System.out.println(selectedCohatitant);
            CoUserBUS cohabitantBUS = new CoUserBUS();
            boolean deleteSuccess = cohabitantBUS.delete(selectedCohatitant);
            System.out.println(deleteSuccess);
            if (deleteSuccess) {
                cohabitantObservableList.remove(selectedCohatitant);
                table__P2_1__1.refresh();
                refreshFormCoUser();
            } else {
                System.err.println("Không thể xóa thành viên từ cơ sở dữ liệu.");
            }
        }
    }

    @FXML
    void xoaKhachHang(ActionEvent event) {
        Member selectedMember = table__P2__1.getSelectionModel().getSelectedItem();
        if (selectedMember != null) {
            MemberBUS tenantBUS = new MemberBUS();
            boolean deleteSuccess = tenantBUS.delete(selectedMember);
            if (deleteSuccess) {
                tenantObservableList.remove(selectedMember);
                table__P2__1.refresh();
                refreshFormMember();
            } else {
                System.err.println("Không thể xóa không gian từ cơ sở dữ liệu.");
            }
        }
    }

    @FXML
    void timKhachHang(KeyEvent event) {
        MemberBUS tenantBUS = new MemberBUS();
        ArrayList<Member> tenants = tenantBUS.searchMembers(TxtField__P2__search.getText(), this.ID);
        ObservableList<Member> tenantSearch = FXCollections.observableArrayList(tenants);
        tenantObservableList.setAll(tenantSearch);
    }

    @FXML
    void timCuDan(KeyEvent event) {
        CoUserBUS cohabitantBUS = new CoUserBUS();
        ArrayList<CoUser> cohabitants = cohabitantBUS.searchCoUsers(TxtField__P2_1__search.getText(), this.ID);
        ObservableList<CoUser> cohabitantSearch = FXCollections.observableArrayList(cohabitants);
        cohabitantObservableList.setAll(cohabitantSearch);
    }

    //

    @FXML
    private TableColumn<MonthlyRentBill, String> ColumnP3__1 = new TableColumn<>();

    @FXML
    private TableColumn<MonthlyRentBill, String> ColumnP3__2 = new TableColumn<>();

    @FXML
    private TableColumn<MonthlyRentBill, String> ColumnP3__3 = new TableColumn<>();

    @FXML
    private TableColumn<MonthlyRentBill, String> ColumnP3__4 = new TableColumn<>();

    @FXML
    private TableColumn<MonthlyRentBill, LocalDate> ColumnP3__5 = new TableColumn<>();

    @FXML
    private TableColumn<MonthlyRentBill, Integer> ColumnP3__6 = new TableColumn<>();

    @FXML
    private TableColumn<MonthlyRentBill, DecimalFormat> ColumnP3__7 = new TableColumn<>();

    @FXML
    private TableColumn<MonthlyRentBill, String> ColumnP3__8 = new TableColumn<>();

    @FXML
    private TextField TxtField__P3__1 = new TextField();

    @FXML
    private TextField TxtField__P3__2 = new TextField();

    @FXML
    private TextField TxtField__P3__3 = new TextField();

    @FXML
    private TextField TxtField__P3__4 = new TextField();

    @FXML
    private TextField TxtField__P3__5 = new TextField();

    @FXML
    private TextField TxtField__P3__6 = new TextField();

    @FXML
    private Button bnt__P3__add;

    @FXML
    private Button bnt__P3__delete;

    @FXML
    private Button bnt__P3__update;

    @FXML
    private Button btn_huyLoc;

    @FXML
    private Button btn_loc;

    @FXML
    private ComboBox<String> comboBox__P3__1 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P3__2 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P3__3 = new ComboBox<>();

    @FXML
    private DatePicker datePicker__P3 = new DatePicker();

    @FXML
    private DatePicker Date__P3__1 = new DatePicker();

    @FXML
    private DatePicker Date__P3__2 = new DatePicker();

    @FXML
    private TableView<MonthlyRentBill> table__P3__1 = new TableView<>();

    private ObservableList<MonthlyRentBill> monthlyRentBillObservableList;

    public ObservableList<MonthlyRentBill> getMonthlyRentBillObservableList() {
        ObservableList<MonthlyRentBill> monthlyRentBillsObservableLists = FXCollections.observableArrayList();
        MemberBUS tenantBUS = new MemberBUS();
        List<Member> tenants = tenantBUS.getMemberWithFacilityID(this.ID);
        MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
        for (Member tenant : tenants) {
            List<MonthlyRentBill> monthlyRentBills = monthlyRentBillBUS
                    .getMonthlyRentBillsWithMemberId(tenant.getMemberID());
            monthlyRentBillsObservableLists.addAll(monthlyRentBills);
        }

        return monthlyRentBillsObservableLists;
    }

    public void initMonthlyRentBill() {
        ColumnP3__1.setCellValueFactory(new PropertyValueFactory<>("monthlyRentBillID"));
        ColumnP3__2.setCellValueFactory(new PropertyValueFactory<>("workspaceID"));
        ColumnP3__3.setCellValueFactory(new PropertyValueFactory<>("memberID"));
        ColumnP3__5.setCellValueFactory(new PropertyValueFactory<>("date"));
        ColumnP3__6.setCellValueFactory(new PropertyValueFactory<>("repaymentPeriod"));
        ColumnP3__7.setCellValueFactory(new PropertyValueFactory<>("totalPayment"));
        ColumnP3__8.setCellValueFactory(new PropertyValueFactory<>("status"));

        monthlyRentBillObservableList = getMonthlyRentBillObservableList();
        table__P3__1.setItems(monthlyRentBillObservableList);
    }

    @FXML
    void showMonthlyRentBill(MouseEvent event) {
        MonthlyRentBill monthlyRentBill = table__P3__1.getSelectionModel().getSelectedItem();
        TxtField__P3__1.setText(monthlyRentBill.getMonthlyRentBillID());
        TxtField__P3__2.setText(monthlyRentBill.getWorkspaceID());
        TxtField__P3__3.setText(monthlyRentBill.getMemberID());
        datePicker__P3.setValue(monthlyRentBill.getDate());
        TxtField__P3__5.setText(String.valueOf(monthlyRentBill.getRepaymentPeriod()));
        TxtField__P3__6.setText(String.valueOf(monthlyRentBill.getTotalPayment()));
        comboBox__P3__3.setValue(monthlyRentBill.getStatus());
    }

    public void refreshFormMonthlyRentBill() {
        TxtField__P3__1.setText("");
        TxtField__P3__2.setText("");
        TxtField__P3__3.setText("");
        datePicker__P3.setValue(null);
        TxtField__P3__5.setText("");
        TxtField__P3__6.setText("");
        comboBox__P3__3.getSelectionModel().clearSelection();
    }

    @FXML
    void suaPhieuThu(ActionEvent event) {
        MonthlyRentBill monthlyRentBill = table__P3__1.getSelectionModel().getSelectedItem();
        monthlyRentBill.setMonthlyRentBillID(TxtField__P3__1.getText());
        monthlyRentBill.setWorkspaceID(TxtField__P3__2.getText());
        monthlyRentBill.setMemberID(TxtField__P3__3.getText());
        monthlyRentBill.setDate(datePicker__P3.getValue());
        monthlyRentBill.setRepaymentPeriod(Integer.parseInt(TxtField__P3__5.getText()));
        monthlyRentBill.setTotalPayment(Double.parseDouble(TxtField__P3__6.getText()));
        monthlyRentBill.setStatus(comboBox__P3__3.getSelectionModel().getSelectedItem());
        MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
        boolean updateSuccess = monthlyRentBillBUS.update(monthlyRentBill);
        if (updateSuccess) {
            int selectedIndex = table__P3__1.getSelectionModel().getSelectedIndex();
            monthlyRentBillObservableList.set(selectedIndex, monthlyRentBill);
            table__P3__1.refresh();
            refreshFormMonthlyRentBill();
        } else {
            System.err.println("Không thể cập nhật phiếu thu trong cơ sở dữ liệu.");
        }
    }

    @FXML
    void themPhieuThu(ActionEvent event) {
        try {
            MonthlyRentBill monthlyRentBill = new MonthlyRentBill();
            monthlyRentBill.setMonthlyRentBillID(TxtField__P3__1.getText());
            String workspaceID = TxtField__P3__2.getText();
            RentalContractBUS checkWorkspaceID = new RentalContractBUS();
            List<RentalContract> leaseAgreementList = checkWorkspaceID.getAll();
            for (RentalContract list: leaseAgreementList) {
                if (list.getWorkspaceID().equals(workspaceID)){
                    monthlyRentBill.setWorkspaceID(workspaceID);
                    monthlyRentBill.setMemberID(list.getMemberID());
                    monthlyRentBill.setDate(LocalDate.now());
                    monthlyRentBill.setRepaymentPeriod(Integer.parseInt(TxtField__P3__5.getText()));

                    Double totalPayment = list.getMonthlyRent();
                    monthlyRentBill.setTotalPayment(totalPayment);
                    monthlyRentBill.setStatus("Chưa thanh toán");

                    MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
                    monthlyRentBillBUS.add(monthlyRentBill);

                    monthlyRentBillObservableList.add(monthlyRentBill);
                    table__P3__1.setItems(monthlyRentBillObservableList);
                    refreshFormMonthlyRentBill();



                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void timPhieuThu(KeyEvent event) {
        MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
        ArrayList<MonthlyRentBill> monthlyRentBills = monthlyRentBillBUS.searchMonthlyRentBills(TxtField__P3__search.getText(), this.ID);
        ObservableList<MonthlyRentBill> search = FXCollections.observableArrayList(monthlyRentBills);
        monthlyRentBillObservableList.setAll(search);
    }

    @FXML
    void xoaPhieuThu(ActionEvent event) {
        MonthlyRentBill monthlyRentBill = table__P3__1.getSelectionModel().getSelectedItem();
        if (monthlyRentBill != null) {
            MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
            boolean deleteSuccess = monthlyRentBillBUS.delete(monthlyRentBill);
            if (deleteSuccess) {
                monthlyRentBillObservableList.remove(monthlyRentBill);
                table__P3__1.refresh();
                refreshFormMonthlyRentBill();
            } else {
                System.err.println("Không thể xóa phiếu thu từ cơ sở dữ liệu.");
            }
        }
    }

    @FXML
    void huyLocPhieuThu(MouseEvent event) {
            monthlyRentBillObservableList = getMonthlyRentBillObservableList();
            table__P3__1.setItems(monthlyRentBillObservableList);
    }

    @FXML
    void locPhieuThu(MouseEvent event) {
        if (Date__P3__1!=null&&Date__P3__2!=null) {
            MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
            ArrayList<MonthlyRentBill> monthlyRentBills = monthlyRentBillBUS.fill(this.ID, Date__P3__1.getValue(), Date__P3__2.getValue());
            ObservableList<MonthlyRentBill> fill = FXCollections.observableArrayList(monthlyRentBills);
            monthlyRentBillObservableList.setAll(fill);
        }
    }


    // Dich Vu

    @FXML
    private TableColumn<Service, String> madv = new TableColumn<>();

    @FXML
    private TableColumn<Service, String> tenDV = new TableColumn<>();

    @FXML
    private TableColumn<Service, Double> giaDV = new TableColumn<>();

    @FXML
    private TableColumn<Service, String> donVi = new TableColumn<>();

    @FXML
    private TableColumn<Service, String> loai = new TableColumn<>();

    @FXML
    private TableView<Service> table__P4__11 = new TableView<>();

    @FXML
    private ComboBox<String> fill_type = new ComboBox<>();

    @FXML
    private TextField TxtField__P4__search1 = new TextField();

    @FXML
    private ComboBox<String> comboBox__P4__11 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P4__21 = new ComboBox<>();

    @FXML
    private ComboBox<String> combox_loaidv = new ComboBox<>();

    @FXML
    private TextField TxtField__P4__11 = new TextField();

    @FXML
    private TextField TxtField__P4__31 = new TextField();

    @FXML
    private TextField TxtField__P4__51 = new TextField();

    @FXML
    private TextField TxtField__P4__61 = new TextField();

    private ObservableList<Service> ServiceList;
    private Service servicedelete;

    public void initService() {
        ServiceList = FXCollections.observableArrayList();
        ServiceBUS serviceBUS = new ServiceBUS();
        ArrayList<Service> services = serviceBUS.getAll();
        ServiceList.addAll(services);
        ObservableList<Service> observableList = FXCollections.observableArrayList(ServiceList);
        madv.setCellValueFactory(new PropertyValueFactory<>("serviceID"));
        tenDV.setCellValueFactory(new PropertyValueFactory<>("name"));
        giaDV.setCellValueFactory(new PropertyValueFactory<>("pricePerUnit"));
        donVi.setCellValueFactory(new PropertyValueFactory<>("unit"));
        loai.setCellValueFactory(new PropertyValueFactory<>("type"));
        table__P4__11.setItems(observableList);
        handleService();
    }

    public void showcomboboxService() {
        Platform.runLater(() -> {
            if (fill_type != null) {
                ObservableList<String> genders = FXCollections.observableArrayList(

                        "mobile",
                        "fixed");
                fill_type.setItems(genders);
            } else {
                System.err.println("comboBox__P1__1 is null. Check FXML and controller connection.");
            }
        });
    }

    public void showcomboboxService1() {
        Platform.runLater(() -> {
            if (combox_loaidv != null) {
                ObservableList<String> genders = FXCollections.observableArrayList(
                        "Tất Cả",
                        "mobile",
                        "fixed");
                combox_loaidv.setItems(genders);
            } else {
                System.err.println("comboBox__P1__1 is null. Check FXML and controller connection.");
            }
        });
    }

    public void handleService() {
        table__P4__11.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                Service selectedRow = table__P4__11.getSelectionModel().getSelectedItem();
                if (selectedRow != null) {
                    TxtField__P4__11.setText(selectedRow.getServiceID());
                    TxtField__P4__31.setText(selectedRow.getName());
                    TxtField__P4__51.setText(String.valueOf(selectedRow.getPricePerUnit()));
                    TxtField__P4__61.setText(selectedRow.getUnit());
                    String type = selectedRow.getType();
                    if (type != null && !type.isEmpty()) {
                        fill_type.setValue(type);
                    } else {
                        fill_type.getSelectionModel().clearSelection();
                    }
                    servicedelete = selectedRow; // Lưu lại hàng đã chọn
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

    private boolean containsNumber(String s) {
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidNumber(String input) {
        for (char c : input.toCharArray()) {
            if (!Character.isDigit(c) && c != '.' && c != '-') {
                return false; // Nếu không phải số, dấu chấm hoặc dấu trừ, trả về false
            }
        }
        return true;
    }

    public void handleAddService() {
        String serviceID = TxtField__P4__11.getText();
        String name = TxtField__P4__31.getText();
        Double pricePerUnitText = Double.parseDouble(TxtField__P4__51.getText());
        String unit = TxtField__P4__61.getText();
        String type = fill_type.getValue();

        String revenueInput = TxtField__P4__51.getText().replaceAll(",", "");
        if (serviceID.isEmpty() || name.isEmpty() || unit.isEmpty()) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }
        if (containsNumber(name)) {
            showAlert("Lỗi", "Tên không được chứa số.", AlertType.ERROR);
            return;
        }
        if (!isValidNumber(revenueInput)) {
            showAlert("Lỗi", "Vui Lòng Nhập Số Giá Dịch Vụ.", AlertType.ERROR);
            return;
        }

        Service newService = new Service();
        newService.setServiceID(serviceID);
        newService.setName(name);
        newService.setPricePerUnit(pricePerUnitText);
        newService.setUnit(unit);
        newService.setType(type);
        ServiceBUS serviceBUS = new ServiceBUS();
        boolean isSuccess = serviceBUS.add(newService);

        if (isSuccess) {
            showAlert("Thành Công", "Thêm Thành Công.", AlertType.CONFIRMATION);
            initService();
        } else {
            showAlert("Lỗi", "Không Thể Thêm.", AlertType.ERROR);
        }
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

    public void handleDeleteService() {
        if (servicedelete == null) {
            showAlert("Lỗi", "Không có dịch vụ nào chọn để xóa", AlertType.ERROR);
            return;
        }
        confirmAndDelete(servicedelete, "Bạn có chắc chắn muốn xóa dịch vụ này không?", () -> {
            ServiceBUS ServiceBUS = new ServiceBUS();
            boolean deleteResult = ServiceBUS.delete(servicedelete);
            if (deleteResult) {
                showAlert("Thành Công", "Xóa Thành Công", AlertType.CONFIRMATION);
                initService();
            } else {
                showAlert("Thất Bại", "Không Thể Xóa", AlertType.ERROR);
            }
        });
    }

    public void handleUpdateService() {
        if (servicedelete == null) {
            showAlert("Lỗi", "Không có dịch vụ nào chọn để sửa", AlertType.ERROR);
            return;
        }
        String serviceID = TxtField__P4__11.getText();
        String name = TxtField__P4__31.getText();
        Double pricePerUnitText = Double.parseDouble(TxtField__P4__51.getText());
        String unit = TxtField__P4__61.getText();
        String type = fill_type.getValue();

        String revenueInput = TxtField__P4__51.getText().replaceAll(",", "");
        if (serviceID.isEmpty() || name.isEmpty() || unit.isEmpty() || type == null) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }
        if (containsNumber(name)) {
            showAlert("Lỗi", "Tên không được chứa số.", AlertType.ERROR);
            return;
        }
        if (!isValidNumber(revenueInput)) {
            showAlert("Lỗi", "Vui Lòng Nhập Số Giá Dịch Vụ.", AlertType.ERROR);
            return;
        }

        Service newService = new Service();
        newService.setServiceID(serviceID);
        newService.setName(name);
        newService.setPricePerUnit(pricePerUnitText);
        newService.setUnit(unit);
        newService.setType(type);
        ServiceBUS serviceBUS = new ServiceBUS();
        boolean isSuccess = serviceBUS.update(newService);

        if (isSuccess) {
            showAlert("Thành Công", "Sửa Thành Công.", AlertType.CONFIRMATION);
            initService();
        } else {
            showAlert("Lỗi", "Không Thể Sửa.", AlertType.ERROR);
        }
    }

    public void handleSelectType() {

        String type = combox_loaidv.getValue();
        if (type.equals("Tất Cả")) {
            ServiceBUS serviceBUS = new ServiceBUS();
            ArrayList<Service> services = serviceBUS.getAll();
            ServiceList.addAll(services);
            ObservableList<Service> observableFacilityList = FXCollections
                    .observableArrayList(services);
            table__P4__11.setItems(observableFacilityList);

        } else {
            ServiceBUS serviceBUS = new ServiceBUS();
            ArrayList<Service> services = serviceBUS.search(type, "Lọc Theo Loại");
            ObservableList<Service> observableFacilityList = FXCollections
                    .observableArrayList(services);
            table__P4__11.setItems(observableFacilityList);
        }

    }
    // Phiếu Dichj Vụ

    @FXML
    private TableColumn<ServiceTicket, String> maPDV = new TableColumn<>();

    @FXML
    private TableColumn<ServiceTicket, String> maPhieuThu = new TableColumn<>();

    @FXML
    private TableColumn<ServiceTicket, String> maDichVu = new TableColumn<>();

    @FXML
    private TableColumn<ServiceTicket, Double> soLuong = new TableColumn<>();

    @FXML
    private TableColumn<ServiceTicket, Double> thanhTien = new TableColumn<>();

    @FXML
    private TableColumn<ServiceTicket, LocalDate> ngayTaoPhieu = new TableColumn<>();

    @FXML
    private TableColumn<ServiceTicket, String> ghiChu = new TableColumn<>();

    @FXML
    private TextField maPhieuDVField = new TextField();

    @FXML
    private TextField maPhieuThuField = new TextField();

    @FXML
    private TextField maDichVuField = new TextField();

    @FXML
    private TextField soLuongField = new TextField();

    @FXML
    private TextField thanhTien1Field = new TextField();

    @FXML
    private DatePicker ngayGhiPicker = new DatePicker();

    @FXML
    private TextArea ghiChuArea = new TextArea();

    @FXML
    private TextField search_phieudv = new TextField();

    @FXML
    private DatePicker dateStart = new DatePicker();

    @FXML
    private DatePicker dateEnd = new DatePicker();

    @FXML
    private Button searchPDV = new Button();

    @FXML
    private Button resetPDV = new Button();

    @FXML
    private TableView<ServiceTicket> table__sericetiket = new TableView<>();

    private ObservableList<ServiceTicket> serviceTicketslist;
    private ServiceTicket serviceTicket;
    private ServiceTicket serviceTicketdelete;

    public void initServiceTicket() {
        serviceTicketslist = FXCollections.observableArrayList();
        ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
        ArrayList<ServiceTicket> serviceTickets = serviceTicketBUS.getAll();
        serviceTicketslist.addAll(serviceTickets);
        ObservableList<ServiceTicket> observableList = FXCollections.observableArrayList(serviceTicketslist);
        maPDV.setCellValueFactory(new PropertyValueFactory<>("serviceTicketID"));
        maPhieuThu.setCellValueFactory(new PropertyValueFactory<>("monthlyRentBillID"));
        maDichVu.setCellValueFactory(new PropertyValueFactory<>("serviceID"));
        soLuong.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        thanhTien.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        ngayTaoPhieu.setCellValueFactory(new PropertyValueFactory<>("Date"));
        ghiChu.setCellValueFactory(new PropertyValueFactory<>("Note"));
        table__sericetiket.setItems(observableList);
        handleServiceTicket();

    }

    public void handleServiceTicket() {
        table__sericetiket.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                ServiceTicket selectedRow = table__sericetiket.getSelectionModel().getSelectedItem();
                if (selectedRow != null) {
//                    System.out.println(selectedRow.getTotalAmount());
                    maPhieuDVField.setText(selectedRow.getServiceTicketID());
                    maPhieuThuField.setText(selectedRow.getMonthlyRentBillID());
                    maDichVuField.setText(selectedRow.getServiceID());
                    soLuongField.setText(String.valueOf(selectedRow.getQuantity()));
                    thanhTien1Field.setText(String.valueOf(selectedRow.getTotalAmount()));
                    ngayGhiPicker.setValue(selectedRow.getDate());
                    ghiChuArea.setText(selectedRow.getNote());
                    serviceTicketdelete = selectedRow;
                }
            }
        });
    }

    public void handleAddServiceTicket() {

        String maPDV = maPhieuDVField.getText();
        String maDichVu = maPhieuThuField.getText();
        String maPhieuThu = maDichVuField.getText();
        Double soLuong = Double.parseDouble(soLuongField.getText());
        Double thanhTien = Double.parseDouble(thanhTien1Field.getText());
        LocalDate ngayGhi = ngayGhiPicker.getValue();
        String ghiChu = ghiChuArea.getText();

        if (maPDV.isEmpty() || maPhieuThu.isEmpty() || maDichVu.isEmpty() || ngayGhi == null) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }

        ServiceTicket service = new ServiceTicket();
        service.setServiceTicketID(maPDV);
        service.setMonthlyRentBillID(maDichVu);
        service.setServiceID(maPhieuThu);
        service.setQuantity(soLuong);
        service.setTotalAmount(thanhTien);
        service.setDate(ngayGhi);
        service.setNote(ghiChu);

        ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
        boolean addResult = serviceTicketBUS.add(service);

        if (addResult) {
            showAlert("Thành Công", "Thêm Phiếu Dịch Vụ Thành Công", AlertType.CONFIRMATION);
            initServiceTicket();
        } else {
            showAlert("Thất Bại", "Không Thể Thêm Phiếu Dịch Vụ", AlertType.ERROR);
        }

        MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
        List<MonthlyRentBill> monthlyRentBillList = monthlyRentBillBUS.getAll();
        LocalDate now = LocalDate.now();
        LocalDate sameDayLastMonth = now.minusMonths(1);

        for (int i = 0; i < monthlyRentBillList.size(); i++) {
            MonthlyRentBill monthlyRentBill = monthlyRentBillList.get(i);
            if (monthlyRentBill.getMonthlyRentBillID().equals(service.getMonthlyRentBillID()) &&
                    (service.getDate().isAfter(sameDayLastMonth) || service.getDate().isEqual(sameDayLastMonth)) &&
                    (service.getDate().isBefore(now) || service.getDate().isEqual(now))) {


                monthlyRentBill.setTotalPayment(monthlyRentBill.getTotalPayment() + service.getTotalAmount());


                // Cập nhật dữ liệu trong ObservableList
                MonthlyRentBillBUS monthlyRentBillBUS1 = new MonthlyRentBillBUS();
                boolean updateSuccess = monthlyRentBillBUS1.update(monthlyRentBill);
                if (updateSuccess) {
                    monthlyRentBillObservableList.set(i, monthlyRentBill);
                    table__P3__1.refresh();
                } else {
                    System.err.println("Không thể cập nhật phiếu thu trong cơ sở dữ liệu.");
                }
                break;
            }
        }


    }

    public void handleDeleteServiceTicket() {
        if (serviceTicketdelete == null) {
            showAlert("Lỗi", "Không có phiếu dịch vụ nào được chọn để xóa", AlertType.ERROR);
            return;
        }

        confirmAndDelete(serviceTicketdelete, "Bạn có chắc chắn muốn xóa phiếu dịch vụ này không?", () -> {
            ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
            boolean deleteResult = serviceTicketBUS.delete(serviceTicketdelete);
            if (deleteResult) {
                showAlert("Thành Công", "Xóa Phiếu Dịch Vụ Thành Công", AlertType.CONFIRMATION);
                initServiceTicket();
            } else {
                showAlert("Thất Bại", "Không Thể Xóa Phiếu Dịch Vụ", AlertType.ERROR);
            }
        });
    }

    public void handleUpdateServiceTicket() {
        if (serviceTicketdelete == null) {
            showAlert("Lỗi", "Không có phiếu dịch vụ nào được chọn để sửa", AlertType.ERROR);
            return;
        }

        String maPDV = maPhieuDVField.getText();
        String maDichVu = maPhieuThuField.getText();
        String maPhieuThu = maDichVuField.getText();
        Double soLuong = Double.parseDouble(soLuongField.getText());
        Double thanhTien = Double.parseDouble(thanhTien1Field.getText());
        LocalDate ngayGhi = ngayGhiPicker.getValue();
        String ghiChu = ghiChuArea.getText();

        if (maPDV.isEmpty() || maDichVu.isEmpty() || ngayGhi == null) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }

        String maPDVCu = serviceTicketdelete.getServiceTicketID();

        ServiceTicket service = new ServiceTicket();
        service.setServiceTicketID(maPDVCu); // Sử dụng ID của bản ghi cần cập nhật
        service.setMonthlyRentBillID(maDichVu);
        service.setServiceID(maPhieuThu);
        service.setQuantity(soLuong);
        service.setTotalAmount(thanhTien);
        service.setDate(ngayGhi);
        service.setNote(ghiChu);

        ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
        boolean updateResult = serviceTicketBUS.update(service);

        if (updateResult) {
            showAlert("Thành Công", "Cập Nhật Phiếu Dịch Vụ Thành Công", AlertType.CONFIRMATION);
            initServiceTicket();
        } else {
            showAlert("Thất Bại", "Không Thể Cập Nhật Phiếu Dịch Vụ", AlertType.ERROR);
        }
    }

    public void searchDayPPDV() {
        LocalDate day1 = dateStart.getValue();
        LocalDate day2 = dateEnd.getValue();
        ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
        ArrayList<ServiceTicket> serviceTickets = serviceTicketBUS.search(day1, day2, "Tìm Theo Ngày");
        ObservableList<ServiceTicket> observableFacilityList = FXCollections
                .observableArrayList(serviceTickets);
        table__sericetiket.setItems(observableFacilityList);
    }

    public void resetDay() {
        ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
        ArrayList<ServiceTicket> serviceTickets = serviceTicketBUS.getAll();
        serviceTicketslist.addAll(serviceTickets);
        ObservableList<ServiceTicket> observableFacilityList = FXCollections
                .observableArrayList(serviceTickets);
        table__sericetiket.setItems(observableFacilityList);
    }

    public void keyenter() {
        Platform.runLater(() -> {
            search_phieudv.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ENTER) {
                    handlesearchId();

                }
            });
        });

    }

    public void handlesearchId() {
        String id = search_phieudv.getText();
        if (id.equals("")) {
            ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
            ArrayList<ServiceTicket> serviceTickets = serviceTicketBUS.getAll();
            serviceTicketslist.addAll(serviceTickets);
            ObservableList<ServiceTicket> observableFacilityList = FXCollections
                    .observableArrayList(serviceTickets);
            table__sericetiket.setItems(observableFacilityList);
        } else {
            ServiceTicketBUS serviceTicketBUS = new ServiceTicketBUS();
            ArrayList<ServiceTicket> serviceTickets = serviceTicketBUS.searchID(id, "Tìm Theo Mã");
            ObservableList<ServiceTicket> observableFacilityList = FXCollections
                    .observableArrayList(serviceTickets);
            table__sericetiket.setItems(observableFacilityList);
        }
    }

    // Phạt
    @FXML
    private TableView<Violation> tableViolation = new TableView<>();

    @FXML
    private TableColumn<Violation, String> maphat = new TableColumn<>();

    @FXML
    private TableColumn<Violation, String> vipham = new TableColumn<>();

    @FXML
    private TableColumn<Violation, Double> tienphat = new TableColumn<>();
    @FXML
    private TextField maPhatField = new TextField();
    @FXML
    private TextField viphamField = new TextField();
    @FXML
    private TextField tienPhatField = new TextField();
    private ObservableList<Violation> violationslist;
    private Violation violation;
    private Violation violationdelete;

    public void initViolation() {
        violationslist = FXCollections.observableArrayList();
        ViolationBUS violationBUS = new ViolationBUS();
        ArrayList<Violation> Violations = violationBUS.getAll();
        violationslist.addAll(Violations);
        ObservableList<Violation> observableList = FXCollections.observableArrayList(violationslist);
        maphat.setCellValueFactory(new PropertyValueFactory<>("violationID"));
        vipham.setCellValueFactory(new PropertyValueFactory<>("name"));

        tienphat.setCellValueFactory(new PropertyValueFactory<>("price"));
        tableViolation.setItems(observableList);
        handleViolation();

    }

    public void handleViolation() {
        tableViolation.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                Violation selectedRow = tableViolation.getSelectionModel().getSelectedItem();
                if (selectedRow != null) {
                    maPhatField.setText(selectedRow.getViolationID());
                    viphamField.setText(selectedRow.getName());
                    tienPhatField.setText(String.valueOf(selectedRow.getPrice()));
                    violationdelete = selectedRow;
                }
            }
        });
    }

    public void handleDeleteViolation() {
        if (violationdelete == null) {
            showAlert("Lỗi", "Không có vi phạm nào được chọn để xóa", AlertType.ERROR);
            return;
        }

        confirmAndDelete(violationdelete, "Bạn có chắc chắn muốn hình phạt này không?", () -> {
            ViolationBUS violationBUS = new ViolationBUS();
            boolean deleteResult = violationBUS.delete(violationdelete);

            if (deleteResult) {
                showAlert("Thành Công", "Xóa vi phạm thành công", AlertType.CONFIRMATION);
                initViolation();
                maPhatField.clear();
                viphamField.clear();
                tienPhatField.clear();
                violationdelete = null;
            } else {
                showAlert("Thất Bại", "Không thể xóa vi phạm", AlertType.ERROR);
            }
        });
    }

    public void handleUpdateViolation() {
        if (violationdelete == null) {
            showAlert("Lỗi", "Không có vi phạm nào được chọn để cập nhật", AlertType.ERROR);
            return;
        }

        String newViolationID = maPhatField.getText();
        String newName = viphamField.getText();
        Double newPrice = Double.parseDouble(tienPhatField.getText());
        if (newName.isEmpty() || newViolationID.isEmpty() || newPrice == null) {
            showAlert("Lỗi", "Tên vi phạm không được để trống", AlertType.ERROR);
            return;
        }

        if (containsNumber(newName)) {
            showAlert("Lỗi", "Tên Không Được Nhập Bằng Số", AlertType.ERROR);
            return;
        }
        String revenueInput1 = tienPhatField.getText().replaceAll(",", "");

        if (!isValidNumber(revenueInput1)) {
            showAlert("Lỗi", "Tiền Phạt Vui Lòng Nhập Bằng Số", AlertType.ERROR);
            return;
        }

        Violation newViolation = new Violation();
        newViolation.setViolationID((newViolationID));
        newViolation.setName(newName);
        newViolation.setPrice(newPrice);
        ViolationBUS violationBUS = new ViolationBUS();
        boolean insertResult = violationBUS.update(newViolation);
        if (insertResult) {
            showAlert("Thành Công", "Sửa vi phạm thành công", AlertType.CONFIRMATION);
            initViolation();
            maPhatField.clear();
            viphamField.clear();
            tienPhatField.clear();
        } else {
            showAlert("Thất Bại", "Không thể thêm vi phạm", AlertType.ERROR);
        }
    }

    public void handleAddViolation() {

        String newViolationID = maPhatField.getText();
        String newName = viphamField.getText();
        Double newPrice = Double.parseDouble(tienPhatField.getText());
        if (newName.isEmpty()) {
            showAlert("Lỗi", "Tên vi phạm không được để trống", AlertType.ERROR);
            return;
        }

        if (newName.isEmpty() || newViolationID.isEmpty() || newPrice == null) {
            showAlert("Lỗi", "Tên vi phạm không được để trống", AlertType.ERROR);
            return;
        }

        if (containsNumber(newName)) {
            showAlert("Lỗi", "Tên Không Được Nhập Bằng Số", AlertType.ERROR);
            return;
        }
        String revenueInput1 = tienPhatField.getText().replaceAll(",", "");

        if (!isValidNumber(revenueInput1)) {
            showAlert("Lỗi", "Tiền Phạt Vui Lòng Nhập Bằng Số", AlertType.ERROR);
            return;
        }

        Violation newViolation = new Violation();
        newViolation.setViolationID((newViolationID));
        newViolation.setName(newName);
        newViolation.setPrice(newPrice);
        ViolationBUS violationBUS = new ViolationBUS();
        boolean insertResult = violationBUS.add(newViolation);
        if (insertResult) {
            showAlert("Thành Công", "Thêm vi phạm thành công", AlertType.CONFIRMATION);
            initViolation();
            maPhatField.clear();
            viphamField.clear();
            tienPhatField.clear();
        } else {
            showAlert("Thất Bại", "Không thể thêm vi phạm", AlertType.ERROR);
        }
    }

    // Phiếu Phạt

    @FXML
    private TableView<ViolationTicket> tableviolationticket = new TableView<>();
    @FXML
    private TableColumn<ViolationTicket, String> mxPP = new TableColumn<>();
    @FXML
    private TableColumn<ViolationTicket, String> mxP = new TableColumn<>();

    @FXML
    private TableColumn<ViolationTicket, String> mxPThu = new TableColumn<>();
    @FXML
    private TableColumn<ViolationTicket, Double> mxThanhTien = new TableColumn<>();
    @FXML
    private TableColumn<ViolationTicket, LocalDate> mxNgayghi = new TableColumn<>();
    @FXML
    private TableColumn<ViolationTicket, String> mxghichu = new TableColumn<>();
    @FXML
    private TextField maPPField = new TextField();
    @FXML
    private TextField maPThuField = new TextField();

    @FXML
    private TextField maphatfied = new TextField();
    @FXML
    private TextField thanhTienField = new TextField();

    @FXML
    private DatePicker ngayGhiPPField = new DatePicker();
    @FXML
    private TextArea ghiChuPPField = new TextArea();

    @FXML
    private TextField price_start = new TextField();

    @FXML
    private TextField price_end = new TextField();

    private ObservableList<ViolationTicket> violationsList;
    private ViolationTicket violationTicketdelete;
    // Page 0
    @FXML
    private Text cccdnfor = new Text();
    @FXML
    private Text dobnfor = new Text();
    @FXML
    private Text gendernfor = new Text();
    @FXML
    private Text IDInfor = new Text();
    @FXML
    private Text nameInfor = new Text();
    @FXML
    private Text phonenfor = new Text();
    @FXML
    private Label datePage0 = new Label();

    public void loadPage0() {
        TimeNow();
        updateInfor();
        totalOfBuldings();
        updatePieChart();
        drawBarChart();
        datePage0.setText(LocalDate.now().toString());
    }

    public void updateInfor() {
        SpaceManagerBUS.getInstance().setInfor(IDInfor, nameInfor, phonenfor, dobnfor, gendernfor, cccdnfor,
                SpaceManagerController.getInstance().getID());
    }

    public void initViolationTicket() {
        violationsList = FXCollections.observableArrayList();
        ViolationTicketBUS violationTicketBUS = new ViolationTicketBUS();
        ArrayList<ViolationTicket> violationTickets = violationTicketBUS.getAll();
        violationsList.addAll(violationTickets);
        ObservableList<ViolationTicket> observableList = FXCollections.observableArrayList(violationsList);
        mxPP.setCellValueFactory(new PropertyValueFactory<>("violationTicketID"));
        mxP.setCellValueFactory(new PropertyValueFactory<>("violationID"));
        mxPThu.setCellValueFactory(new PropertyValueFactory<>("monthlyRentBillID"));
        mxThanhTien.setCellValueFactory(new PropertyValueFactory<>("price"));
        mxNgayghi.setCellValueFactory(new PropertyValueFactory<>("date"));
        mxghichu.setCellValueFactory(new PropertyValueFactory<>("note"));
        tableviolationticket.setItems(observableList);
        handleViolationTicket();
    }

    public void handleViolationTicket() {
        tableviolationticket.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                ViolationTicket selectedRow = tableviolationticket.getSelectionModel().getSelectedItem();
                if (selectedRow != null) {
                    maPPField.setText(selectedRow.getViolationTicketID());
                    maphatfied.setText(selectedRow.getViolationID());
                    maPThuField.setText(selectedRow.getMonthlyRentBillID());
                    thanhTienField.setText(String.valueOf(selectedRow.getPrice()));
                    ngayGhiPPField.setValue(selectedRow.getDate());
                    ghiChuPPField.setText(selectedRow.getNote());
                    violationTicketdelete = selectedRow;
                }
            }
        });
    }

    public void handleDeleteViolationTicket() {
        if (violationTicketdelete == null) {
            showAlert("Lỗi", "Không có phiếu vi phạm nào được chọn để xóa", AlertType.ERROR);
            return;
        }

        confirmAndDelete(violationTicketdelete, "Bạn có chắc xóa phiếu vi pham này không ", () -> {
            try {
                ViolationTicketBUS violationTicketBUS = new ViolationTicketBUS();
                boolean deleteResult = violationTicketBUS
                        .delete(violationTicketdelete);

                if (deleteResult) {
                    showAlert("Thành Công", "Xóa phiếu vi phạm thành công", AlertType.CONFIRMATION);
                    initViolationTicket();
                } else {
                    showAlert("Thất Bại", "Không thể xóa phiếu vi phạm", AlertType.ERROR);
                }
            } catch (Exception e) {
                showAlert("Lỗi", "Đã xảy ra lỗi khi xóa phiếu vi phạm: " + e.getMessage(), AlertType.ERROR);
                e.printStackTrace();
            }
        });
    }

    public void handleAddViolationTicket() {

        String maPPhat = maPPField.getText();
        String maPhieuThu = maphatfied.getText();
        String maDichVu = maPThuField.getText();
        LocalDate ngayGhi = ngayGhiPPField.getValue();
        String ghiChu = ghiChuPPField.getText();
        Double thanhTien = Double.parseDouble(thanhTienField.getText());

        if (maPPhat.isEmpty() || maPhieuThu.isEmpty() || maDichVu.isEmpty() || ngayGhi == null) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }

        ViolationTicket violationTickets = new ViolationTicket();
        violationTickets.setViolationTicketID(maPPhat);
        violationTickets.setMonthlyRentBillID(maDichVu);
        violationTickets.setViolationID(maPhieuThu);
        violationTickets.setDate(ngayGhi);
        violationTickets.setPrice(thanhTien);
        violationTickets.setNote(ghiChu);

        ViolationTicketBUS violationTicketBUS = new ViolationTicketBUS();
        boolean updateResult = violationTicketBUS.add(violationTickets);

        if (updateResult) {
            showAlert("Thành Công", "Thêm vi phạm thành công", AlertType.CONFIRMATION);
            initViolationTicket();

        } else {
            showAlert("Thất Bại", "Không thể thêm vi phạm", AlertType.ERROR);
        }

        MonthlyRentBillBUS monthlyRentBillBUS = new MonthlyRentBillBUS();
        List<MonthlyRentBill> monthlyRentBillList = monthlyRentBillBUS.getAll();
        LocalDate now = LocalDate.now();
        LocalDate sameDayLastMonth = now.minusMonths(1);

        for (int i = 0; i < monthlyRentBillList.size(); i++) {
            MonthlyRentBill monthlyRentBill = monthlyRentBillList.get(i);
            if (monthlyRentBill.getMonthlyRentBillID().equals(violationTickets.getMonthlyRentBillID()) &&
                    (violationTickets.getDate().isAfter(sameDayLastMonth) || violationTickets.getDate().isEqual(sameDayLastMonth)) &&
                    (violationTickets.getDate().isBefore(now) || violationTickets.getDate().isEqual(now))) {


                monthlyRentBill.setTotalPayment(monthlyRentBill.getTotalPayment() + violationTickets.getPrice());


                // Cập nhật dữ liệu trong ObservableList
                MonthlyRentBillBUS monthlyRentBillBUS1 = new MonthlyRentBillBUS();
                boolean updateSuccess = monthlyRentBillBUS1.update(monthlyRentBill);
                if (updateSuccess) {
                    monthlyRentBillObservableList.set(i, monthlyRentBill);
                    table__P3__1.refresh();
                } else {
                    System.err.println("Không thể cập nhật phiếu thu trong cơ sở dữ liệu.");
                }
                break;
            }
        }

    }

    public void handleUpdateViolationTicket() {
        if (violationTicketdelete == null) {
            showAlert("Thất Bại", "Không có phiếu phạt nào chọn để sửa", AlertType.ERROR);
        }
        String maPPhat = maPPField.getText();
        String maPhieuThu = maphatfied.getText();
        String maDichVu = maPThuField.getText();
        LocalDate ngayGhi = ngayGhiPPField.getValue();
        String ghiChu = ghiChuPPField.getText();
        Double thanhTien = Double.parseDouble(thanhTienField.getText());

        if (maPPhat.isEmpty() || maPhieuThu.isEmpty() || maDichVu.isEmpty() || ngayGhi == null) {
            showAlert("Lỗi", "Vui lòng nhập đầy đủ thông tin.", AlertType.ERROR);
            return;
        }

        ViolationTicket violationTickets = new ViolationTicket();
        violationTickets.setViolationTicketID(maPPhat);
        violationTickets.setMonthlyRentBillID(maDichVu);
        violationTickets.setViolationID(maPhieuThu);
        violationTickets.setDate(ngayGhi);
        violationTickets.setPrice(thanhTien);
        violationTickets.setNote(ghiChu);

        ViolationTicketBUS violationTicketBUS = new ViolationTicketBUS();
        boolean updateResult = violationTicketBUS.update(violationTickets);

        if (updateResult) {
            showAlert("Thành Công", "Sửa vi phạm thành công", AlertType.CONFIRMATION);
            initViolationTicket();
        } else {
            showAlert("Thất Bại", "Không thể sửa vi phạm", AlertType.ERROR);
        }

    }

    public void search_price() {
        Double text1=Double.parseDouble(price_start.getText());
        Double text2 = Double.parseDouble(price_end.getText());
        ViolationTicketBUS violationTicketBUS = new ViolationTicketBUS();
        ArrayList<ViolationTicket> violationTickets = violationTicketBUS.search(text1, text2,"Lọc Theo Giá");
        ObservableList<ViolationTicket> observableList = FXCollections.observableArrayList(violationTickets);
        tableviolationticket.setItems(observableList);
    }

    @FXML
    private TableColumn<Equipment, String> ColumnP5__1 = new TableColumn<>();

    @FXML
    private TableColumn<Equipment, String> ColumnP5__2 = new TableColumn<>();

    @FXML
    private TableColumn<Equipment, String> ColumnP5__3 = new TableColumn<>();

    @FXML
    private TableColumn<Equipment, String> ColumnP5__4 = new TableColumn<>();

    @FXML
    private TableColumn<Equipment, Double> ColumnP5__5 = new TableColumn<>();

    @FXML
    private TextField TxtField__P5__1 = new TextField();

    @FXML
    private TextField TxtField__P5__2 = new TextField();

    @FXML
    private TextField TxtField__P5__3 = new TextField();

    @FXML
    private TextField TxtField__P5__4 = new TextField();

    @FXML
    private TextField TxtField__P5__search = new TextField();

    @FXML
    private Button bnt__P5__add;

    @FXML
    private Button bnt__P5__delete;

    @FXML
    private Button bnt__P5__update;

    @FXML
    private ComboBox<String> comboBox__P5__1 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P5__2 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P5__3 = new ComboBox<>();

    @FXML
    private TableView<Equipment> table__P5__1 = new TableView<>();

    private ObservableList<Equipment> furnitureObservableList;

    public ObservableList<Equipment> getEquipmentObservableList() {
        ObservableList<Equipment> furnitureObservableList1 = FXCollections.observableArrayList();
        RentalContractBUS leaseAgreementBUS = new RentalContractBUS();
        EquipmentBUS furnitureBUS = new EquipmentBUS();
        List<RentalContract> leaseAgreements = leaseAgreementBUS.getRentalContractsWithSpaceManagerID(this.ID);
        for (RentalContract leaseAgreement : leaseAgreements) {
            List<Equipment> furnitureList = furnitureBUS.getEquipmentByWorkspaceID(leaseAgreement.getWorkspaceID());
            furnitureObservableList1.addAll(furnitureList);
        }

        return furnitureObservableList1;
    }

    public void initEquipment() {
        ColumnP5__1.setCellValueFactory(new PropertyValueFactory<>("equipmentID"));
        ColumnP5__2.setCellValueFactory(new PropertyValueFactory<>("workspaceID"));
        ColumnP5__3.setCellValueFactory(new PropertyValueFactory<>("nameEquipment"));
        ColumnP5__4.setCellValueFactory(new PropertyValueFactory<>("conditionEquipment"));
        ColumnP5__5.setCellValueFactory(new PropertyValueFactory<>("price"));
        furnitureObservableList = getEquipmentObservableList();
        table__P5__1.setItems(furnitureObservableList);
    }

    public void refreshFormEquipment() {
        TxtField__P5__1.setText("");
        TxtField__P5__2.setText("");
        TxtField__P5__3.setText("");
        comboBox__P5__3.setValue(null);
        TxtField__P5__4.setText("");
    }

    @FXML
    void showEquipment(MouseEvent event) {
        Equipment furniture = table__P5__1.getSelectionModel().getSelectedItem();
        TxtField__P5__1.setText(furniture.getEquipmentID());
        TxtField__P5__2.setText(furniture.getWorkspaceID());
        TxtField__P5__3.setText(furniture.getName());
        comboBox__P5__3.setValue(furniture.getCondition());
        TxtField__P5__4.setText(String.valueOf(furniture.getPrice()));
    }

    @FXML
    void suaNoiThat(ActionEvent event) {
        Equipment furniture = table__P5__1.getSelectionModel().getSelectedItem();
        furniture.setEquipmentID(TxtField__P5__1.getText());
        furniture.setWorkspaceID(TxtField__P5__2.getText());
        furniture.setName(TxtField__P5__3.getText());
        furniture.setConditionEquipment(comboBox__P5__3.getSelectionModel().getSelectedItem());
        furniture.setPrice(Double.parseDouble(TxtField__P5__4.getText()));
        EquipmentBUS furnitureBUS = new EquipmentBUS();
        boolean updateSuccess = furnitureBUS.update(furniture);
        if (updateSuccess) {
            int selectedIndex = table__P5__1.getSelectionModel().getSelectedIndex();
            furnitureObservableList.set(selectedIndex, furniture);
            table__P5__1.refresh();
            refreshFormEquipment();
        } else {
            System.err.println("Không thể cập nhật nội thất trong cơ sở dữ liệu.");
        }
    }

    @FXML
    void themNoiThat(ActionEvent event) {
        try {
            Equipment furniture = new Equipment();
            furniture.setEquipmentID(TxtField__P5__1.getText());
            furniture.setWorkspaceID(TxtField__P5__2.getText());
            furniture.setNameEquipment(TxtField__P5__3.getText());
            furniture.setPrice(Double.parseDouble(TxtField__P5__4.getText()));
            furniture.setCondition(comboBox__P5__3.getSelectionModel().getSelectedItem());

            EquipmentBUS furnitureBUS = new EquipmentBUS();
            furnitureBUS.add(furniture);

            furnitureObservableList.add(furniture);
            refreshFormEquipment();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void timNoiThat(KeyEvent event) {
        EquipmentBUS furnitureBUS = new EquipmentBUS();
        ArrayList<Equipment> furnitures = furnitureBUS.searchWorkspaces(TxtField__P5__search.getText(), this.ID);
        ObservableList<Equipment> furnitureSearch = FXCollections.observableArrayList(furnitures);
        furnitureObservableList.setAll(furnitureSearch);
    }

    @FXML
    void xoaNoiThat(ActionEvent event) {
        Equipment selectedWorkspace = table__P5__1.getSelectionModel().getSelectedItem();
        if (selectedWorkspace != null) {
            EquipmentBUS apartmentBUS = new EquipmentBUS();
            boolean deleteSuccess = apartmentBUS.delete(selectedWorkspace);
            if (deleteSuccess) {
                furnitureObservableList.remove(selectedWorkspace);
                table__P5__1.refresh();
                refreshFormEquipment();
            } else {
                System.err.println("Không thể xóa không gian từ cơ sở dữ liệu.");
            }
        }
    }

    @FXML
    private TableColumn<RentalContract, String> ColumnP6__1 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, String> ColumnP6__2 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, String> ColumnP6__3 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, String> ColumnP6__4 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, LocalDate> ColumnP6__5 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, LocalDate> ColumnP6__6 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, LocalDate> ColumnP6__7 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, Double> ColumnP6__8 = new TableColumn<>();

    @FXML
    private TableColumn<RentalContract, Double> ColumnP6__9 = new TableColumn<>();

    @FXML
    private DatePicker DP_P6_1 = new DatePicker();

    @FXML
    private DatePicker DP_P6_2 = new DatePicker();

    @FXML
    private DatePicker DP_P6_3 = new DatePicker();

    @FXML
    private TextField TxtField__P6__1 = new TextField();

    @FXML
    private TextField TxtField__P6__2 = new TextField();

    @FXML
    private TextField TxtField__P6__3 = new TextField();

    @FXML
    private TextField TxtField__P6__4 = new TextField();

    @FXML
    private TextField TxtField__P6__5 = new TextField();

    @FXML
    private TextField TxtField__P6__6 = new TextField();

    @FXML
    private TextField TxtField__P6__search = new TextField();

    @FXML
    private Button bnt__P6__add;

    @FXML
    private Button bnt__P6__delete;

    @FXML
    private Button bnt__P6__update;

    @FXML
    private ComboBox<String> comboBox__P6__1 = new ComboBox<>();

    @FXML
    private ComboBox<String> comboBox__P6__2 = new ComboBox<>();

    @FXML
    private ComboBox<Double> comboBox__P6__3 = new ComboBox<>();

    @FXML
    private TableView<RentalContract> table__P6__1 = new TableView<>();

    private ObservableList<RentalContract> leaseAgreementObservableList;

    public ObservableList<RentalContract> getRentalContractObservableList() {
        ObservableList<RentalContract> leaseAgreementObservableList1 = FXCollections.observableArrayList();
        RentalContractBUS leaseAgreementBUS = new RentalContractBUS();
        List<RentalContract> leaseAgreementList = leaseAgreementBUS.getRentalContractsWithSpaceManagerID(this.ID);
        leaseAgreementObservableList1.addAll(leaseAgreementList);
        return leaseAgreementObservableList1;
    }

    public void initRentalContract() {
        ColumnP6__1.setCellValueFactory(new PropertyValueFactory<>("rentalContractID"));
        ColumnP6__2.setCellValueFactory(new PropertyValueFactory<>("memberID"));
        ColumnP6__3.setCellValueFactory(new PropertyValueFactory<>("workspaceID"));
        ColumnP6__4.setCellValueFactory(new PropertyValueFactory<>("spaceManagerID"));
        ColumnP6__5.setCellValueFactory(new PropertyValueFactory<>("signingDate"));
        ColumnP6__6.setCellValueFactory(new PropertyValueFactory<>("leaseStartDate"));
        ColumnP6__7.setCellValueFactory(new PropertyValueFactory<>("leaseEndDate"));
        ColumnP6__8.setCellValueFactory(new PropertyValueFactory<>("deposit"));
        ColumnP6__9.setCellValueFactory(new PropertyValueFactory<>("monthlyRent"));
        leaseAgreementObservableList = getRentalContractObservableList();
        table__P6__1.setItems(leaseAgreementObservableList);
    }

    @FXML
    void showRentalContract(MouseEvent event) {
        RentalContract leaseAgreement = table__P6__1.getSelectionModel().getSelectedItem();
        TxtField__P6__1.setText(leaseAgreement.getRentalContractID());
        TxtField__P6__2.setText(leaseAgreement.getMemberID());
        TxtField__P6__3.setText(leaseAgreement.getSpaceManagerID());
        TxtField__P6__4.setText(leaseAgreement.getWorkspaceID());
        DP_P6_1.setValue(leaseAgreement.getSigningDate());
        DP_P6_2.setValue(leaseAgreement.getLeaseStartDate());
        DP_P6_3.setValue(leaseAgreement.getLeaseEndDate());
        comboBox__P6__3.setValue(leaseAgreement.getLeaseTerm());
        TxtField__P6__5.setText(String.valueOf(leaseAgreement.getDeposit()));
        TxtField__P6__6.setText(String.valueOf(leaseAgreement.getMonthlyRent()));
    }

    private void refreshFormRentalContract() {
        TxtField__P6__1.setText("");
        TxtField__P6__2.setText("");
        TxtField__P6__3.setText("");
        TxtField__P6__4.setText("");
        DP_P6_1.setValue(null);
        DP_P6_2.setValue(null);
        DP_P6_3.setValue(null);
        comboBox__P6__3.setValue(null);
        TxtField__P6__5.setText("");
        TxtField__P6__6.setText("");
    }

    @FXML
    void suaHopDong(ActionEvent event) {
        RentalContract leaseAgreement = table__P6__1.getSelectionModel().getSelectedItem();
        leaseAgreement.setRentalContractID(TxtField__P6__1.getText());
        leaseAgreement.setMemberID(TxtField__P6__2.getText());
        leaseAgreement.setSpaceManagerID(TxtField__P6__3.getText());
        leaseAgreement.setWorkspaceID((TxtField__P6__4.getText()));
        leaseAgreement.setSigningDate(DP_P6_1.getValue());
        leaseAgreement.setLeaseStartDate(DP_P6_2.getValue());
        leaseAgreement.setLeaseEndDate(DP_P6_3.getValue());
        leaseAgreement.setLeaseTerm(comboBox__P6__3.getValue());
        leaseAgreement.setDeposit(Double.parseDouble(TxtField__P6__5.getText()));
        leaseAgreement.setMonthlyRent(Double.parseDouble(TxtField__P6__6.getText()));
        RentalContractBUS leaseAgreementBUS = new RentalContractBUS();
        boolean updateSuccess = leaseAgreementBUS.update(leaseAgreement);
        if (updateSuccess) {
            int selectedIndex = table__P6__1.getSelectionModel().getSelectedIndex();
            leaseAgreementObservableList.set(selectedIndex, leaseAgreement);
            table__P6__1.refresh();
            refreshFormRentalContract();
        } else {
            System.err.println("Không thể cập nhật hợp đồng trong cơ sở dữ liệu.");
        }
    }

    @FXML
    void themHopDong(ActionEvent event) {
        try {
            RentalContract leaseAgreement = new RentalContract();
            leaseAgreement.setRentalContractID(TxtField__P6__1.getText());
            leaseAgreement.setMemberID(TxtField__P6__2.getText());
            leaseAgreement.setWorkspaceID((TxtField__P6__3.getText()));
            leaseAgreement.setSpaceManagerID(ID);
            leaseAgreement.setSigningDate(DP_P6_1.getValue());
            leaseAgreement.setLeaseStartDate(DP_P6_2.getValue());
            leaseAgreement.setLeaseEndDate(DP_P6_3.getValue());
            leaseAgreement.setLeaseTerm(comboBox__P6__3.getValue());
            leaseAgreement.setDeposit(Double.parseDouble(TxtField__P6__5.getText()));
            leaseAgreement.setMonthlyRent(Double.parseDouble(TxtField__P6__6.getText()));
            RentalContractBUS leaseAgreementBUS = new RentalContractBUS();
            leaseAgreementBUS.add(leaseAgreement);

            leaseAgreementObservableList.add(leaseAgreement);
            refreshFormRentalContract();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void timHopDong(KeyEvent event) {
        RentalContractBUS leaseAgreementBUS = new RentalContractBUS();
        ArrayList<RentalContract> leaseAgreements = leaseAgreementBUS.searchWorkspaces(TxtField__P6__search.getText(), this.ID);
        ObservableList<RentalContract> leaseAgreementSearch = FXCollections.observableArrayList(leaseAgreements);
        leaseAgreementObservableList.setAll(leaseAgreementSearch);
    }

    @FXML
    void xoaHopDong(ActionEvent event) {
        RentalContract select = table__P6__1.getSelectionModel().getSelectedItem();
        if (select != null) {
            RentalContractBUS leaseAgreementBUS = new RentalContractBUS();
            boolean deleteSuccess = leaseAgreementBUS.delete(select);
            if (deleteSuccess) {
                leaseAgreementObservableList.remove(select);
                table__P6__1.refresh();
                refreshFormRentalContract();
            } else {
                System.err.println("Không thể xóa hợp đồng từ cơ sở dữ liệu.");
            }
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            comboBox__P1__3.getItems().addAll("Cơ bản", "Đầy đủ", "Không có");
            comboBox__P1__3.setPromptText("");
            initWorkspace();
            comboBox__P2__3.getItems().addAll("Nam", "Nữ");
            comboBox__P2__3.setPromptText("");
            initMember();
            initCoUser();
            comboBox__P2_1__3.getItems().addAll("Nam", "Nữ");
            comboBox__P2_1__3.setPromptText("");

            comboBox__P3__3.getItems().addAll("Đã trả", "Chưa trả", "Quá hạn");
            comboBox__P3__3.setPromptText("");
            initMonthlyRentBill();

            comboBox__P5__3.getItems().addAll("Mới", "Cũ");
            comboBox__P5__3.setPromptText("");
            initEquipment();

            comboBox__P1__2.getItems().addAll("Cơ bản", "Đầy đủ", "Không có");
            comboBox__P1__2.setPromptText("");
            // Chạy page 0
            loadPage0();

            // Dich Vu
            initService();
            showcomboboxService();
            showcomboboxService1();

            // Phieu Dich Vu
            initServiceTicket();

            // phat
            initViolation();

            // Phieu Phat
            keyenter();
            initViolationTicket();

            comboBox__P6__3.getItems().addAll(6.0, 12.0);
            comboBox__P6__3.setPromptText("");
            initRentalContract();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void logOut(ActionEvent actionEvent) {
        Stage primaryStage = com.innospace.app.SpaceManager.getPrimaryStage();
        if (primaryStage==null){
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