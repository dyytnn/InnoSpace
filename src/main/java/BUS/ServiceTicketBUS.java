package BUS;

import DAO.FacilityDAO;
import DAO.MonthlyRentBillDAO;
import DAO.MemberDAO;
import DAO.ServiceDAO;
import DAO.ServiceTicketDAO;
import DAO.ViolationDAO;
import DAO.ViolationTicketDAO;
import DAO.WorkspaceDAO;
import DTO.Facility;
import DTO.Member;
import DTO.MonthlyRentBill;
import DTO.Service;
import DTO.ServiceTicket;
import DTO.ServiceUsuage;
import DTO.Violation;
import DTO.ViolationTicket;
import DTO.Workspace;
import com.innospace.app.CustomerController;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.UnitValue;
import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.awt.*;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;

public class ServiceTicketBUS {
    private ArrayList<ServiceTicket> serviceTickets = new ArrayList<>();

    private static ServiceTicketBUS instance;

    public static ServiceTicketBUS getInstance() {
        if (instance == null) {
            instance = new ServiceTicketBUS();
        }
        return instance;
    }

    public ServiceTicketBUS() {
        this.serviceTickets = ServiceTicketDAO.getInstance().selectAll();
    }

    public ArrayList<ServiceTicket> getAll() {
        ServiceTicketDAO serviceTicketDAO = ServiceTicketDAO.getInstance();
        return serviceTicketDAO.selectAll();
    }

    public boolean add(ServiceTicket serviceTicket) {
        boolean check = ServiceTicketDAO.getInstance().insert(serviceTicket) != 0;
        if (check) {
            this.serviceTickets.add(serviceTicket);
        }
        return check;
    }

    public boolean delete(ServiceTicket serviceTicket) {
        boolean check = ServiceTicketDAO.getInstance().delete(serviceTicket.getServiceTicketID()) != 0;
        if (check) {
            this.serviceTickets.remove(serviceTicket);
        }
        return check;
    }

    public boolean update(ServiceTicket serviceTicket) {
        boolean check = ServiceTicketDAO.getInstance().update(serviceTicket) != 0;
        if (check) {
            int index = getIndexByServiceTicketID(serviceTicket.getServiceTicketID());
            if (index != -1) {
                this.serviceTickets.set(index, serviceTicket);
            }
        }
        return check;
    }

    public int getIndexByServiceTicketID(String serviceTicketID) {
        for (int i = 0; i < this.serviceTickets.size(); i++) {
            if (Objects.equals(this.serviceTickets.get(i).getServiceTicketID(), serviceTicketID)) {
                return i;
            }
        }
        return -1; // Not found
    }
    public int countRows(){
        return ServiceTicketDAO.getInstance().countRows() + 1;
    }
    public ArrayList<String> getCurrentMonthMonthlyRentBillIDsByMemberID(String memberID) {
        return ServiceTicketDAO.getInstance().getCurrentMonthMonthlyRentBillIDsByMemberID(CustomerController.getInstance().getID());
    }


    public ArrayList<ServiceTicket> search(LocalDate day1, LocalDate day2, String type) {
        ArrayList<ServiceTicket> resul = new ArrayList<>();
        if (day1 == null || day2 == null) {
            return resul;
        }

        switch (type) {
            case "Tìm Theo Ngày" -> {
                for (ServiceTicket i : serviceTickets) {
                    LocalDate res = i.getDate();
                    if (!res.isBefore(day1) && !res.isAfter(day2)) {
                        resul.add(i);
                    }
                }
            }

        }

        return resul;

    }

    public ArrayList<ServiceTicket> searchID(String Text, String type) {
        ArrayList<ServiceTicket> resul = new ArrayList<>();
        if (Text == null) {
            return resul;
        }
        Text = Text.toLowerCase();
        switch (type) {
            case "Tìm Theo Mã" -> {
                for (ServiceTicket i : serviceTickets) {
                    if (i.getServiceTicketID().toLowerCase().contains(Text) || i.getServiceID().toLowerCase()
                            .contains(Text) || i.getMonthlyRentBillID().toLowerCase().contains(Text)) {
                        resul.add(i);
                    }
                }
            }

        }

        return resul;

    }

    public void exportDPF(String url, String id) {
        ServiceTicket ticket = ServiceTicketDAO.getInstance().selectById(id);
        Service service = ServiceDAO.getInstance().selectById(ticket.getServiceID());
        String dest = url + java.io.File.separator + "PhieuDichVu"+ticket.getServiceTicketID()+".pdf";
        try {
            // Tạo PdfWriter
            PdfWriter writer = new PdfWriter(dest);

            // Tạo PdfDocument
            PdfDocument pdfDoc = new PdfDocument(writer);

            // Tạo Document
            Document document = new Document(pdfDoc);

            // Sử dụng font hỗ trợ tiếng Việt
            String fontPath = "src/DejaVuSans.ttf";  // Cập nhật đường dẫn tới font của bạn
            PdfFont font = PdfFontFactory.createFont(fontPath, PdfEncodings.IDENTITY_H, true);

            String logoPath = "src/main/resources/Picture/logo.jpg";  // Đường dẫn tới logo của bạn
            ImageData imageData = ImageDataFactory.create(logoPath);
            com.itextpdf.layout.element.Image logo = new Image(imageData).scaleToFit(100, 100).setFixedPosition(20, 750);  // Định vị và kích thước logo
            document.add(logo);

            Paragraph companyInfo = new Paragraph("INNOSpace - Co-working Space\n"
                    + "Địa chỉ: Hà Nội | TP. Hồ Chí Minh | Đà Nẵng | Hải Phòng | Cần Thơ\n"
                    + "Điện thoại: (028) 38354004\n"
                    + "Email: contact@innospace.vn")
                    .setFont(font)
                    .setFontSize(8)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMarginBottom(10);  // Add space after company info
            document.add(companyInfo);

            // Thêm tiêu đề
            Paragraph title = new Paragraph("Phiếu Dịch Vụ")
                    .setFont(font)
                    .setBold()
                    .setFontSize(20)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMarginBottom(20);  // Add space after title
            document.add(title);

            document.add(new Paragraph("Dịch vụ: " + service.getName()).setFont(font));
            document.add(new Paragraph("---------------------------------------------------------------------------------").setFont(font));
            document.add(new Paragraph("Mã phiếu dịch vụ: " + ticket.getServiceTicketID()).setFont(font));
            document.add(new Paragraph("---------------------------------------------------------------------------------").setFont(font));
            document.add(new Paragraph("Mã hóa đơn tiền thuê hàng tháng: " + ticket.getMonthlyRentBillID()).setFont(font));
            document.add(new Paragraph("---------------------------------------------------------------------------------").setFont(font));
            document.add(new Paragraph("Mã dịch vụ: " + ticket.getServiceID()).setFont(font));
            document.add(new Paragraph("---------------------------------------------------------------------------------").setFont(font));
            document.add(new Paragraph("Số lượng: " + (ticket.getQuantity() != null ? ticket.getQuantity().toString() : "")).setFont(font));
            document.add(new Paragraph("---------------------------------------------------------------------------------").setFont(font));
            document.add(new Paragraph("Tổng số tiền: " + (ticket.getTotalAmount() != null ? ticket.getTotalAmount().toString() : "")).setFont(font));
            document.add(new Paragraph("---------------------------------------------------------------------------------").setFont(font));
            document.add(new Paragraph("Ngày: " + (ticket.getDate() != null ? ticket.getDate().toString() : "")).setFont(font));
            document.add(new Paragraph("---------------------------------------------------------------------------------").setFont(font));
            document.add(new Paragraph("Ghi chú: " + ticket.getNote()).setFont(font));

            // Đóng tài liệu
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void exportMonthlyBillPDF(String outputDir, String monthlyRentBillID) {
        MonthlyRentBill bill = MonthlyRentBillDAO.getInstance().selectById(monthlyRentBillID);
        if (bill == null) { System.err.println("Không tìm thấy phiếu: " + monthlyRentBillID); return; }

        Member member = MemberDAO.getInstance().selectById(bill.getMemberID());
        Workspace workspace = WorkspaceDAO.getInstance().selectById(bill.getWorkspaceID());
        Facility facility = (workspace != null) ? FacilityDAO.getInstance().selectById(workspace.getFacilityID()) : null;
        java.util.List<ServiceTicket> serviceTickets = ServiceTicketDAO.getInstance().selectByMonthlyRentBillID(monthlyRentBillID);
        java.util.List<ViolationTicket> violationTickets = ViolationTicketDAO.getInstance().getidViolationTicket(monthlyRentBillID);

        String dest = outputDir + java.io.File.separator + "HoaDon_" + monthlyRentBillID + ".pdf";
        try {
            PdfWriter writer = new PdfWriter(dest);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            String fontPath = "src/DejaVuSans.ttf";
            PdfFont font = PdfFontFactory.createFont(fontPath, PdfEncodings.IDENTITY_H, true);
            PdfFont fontBold = PdfFontFactory.createFont(fontPath, PdfEncodings.IDENTITY_H, true);

            String logoPath = "src/main/resources/Picture/innospace_logo.png";
            ImageData imageData = ImageDataFactory.create(logoPath);
            Image logo = new Image(imageData).scaleToFit(90, 90).setFixedPosition(30, 740);
            document.add(logo);

            String facilityName = (facility != null) ? facility.getNameFacility() : "INNOSpace";
            String facilityAddr = (facility != null)
                    ? facility.getAddress_Facility() + ", " + facility.getDistrict_Facility() + ", " + facility.getCity_Facility()
                    : "";
            document.add(new Paragraph(facilityName + " - Co-working Space\n"
                    + "Địa chỉ: " + facilityAddr + "\n"
                    + "Điện thoại: (028) 38354004  |  Email: contact@innospace.vn")
                    .setFont(font).setFontSize(9).setTextAlignment(TextAlignment.CENTER).setMarginBottom(5));

            document.add(new Paragraph("HÓA ĐƠN PHIẾU THU TIỀN THÁNG")
                    .setFont(fontBold).setBold().setFontSize(16)
                    .setTextAlignment(TextAlignment.CENTER).setMarginBottom(10));

            document.add(new Paragraph("Mã phiếu thu tiền: " + bill.getMonthlyRentBillID()).setFont(font).setFontSize(10));
            if (member != null) {
                document.add(new Paragraph("Thành viên: " + member.getLastName() + " " + member.getFirstName()
                        + "  |  SĐT: " + member.getPhoneNumber()).setFont(font).setFontSize(10));
            }
            String roomInfo = (workspace != null) ? "Phòng " + workspace.getRoomNumber() : bill.getWorkspaceID();
            document.add(new Paragraph("Không gian làm việc: " + roomInfo
                    + "  |  Ngày xuất phiếu: " + bill.getDate()).setFont(font).setFontSize(10));
            document.add(new Paragraph(" ").setFont(font).setFontSize(6));

            float[] colWidths = {30, 70, 150, 50, 70, 50, 70, 120};
            Table table = new Table(UnitValue.createPercentArray(colWidths)).useAllAvailableWidth();
            String[] headers = {"STT", "Ngày", "Tên dịch vụ/phạt", "Đơn vị", "Giá/đơn vị (VND)", "Số lượng", "Thành tiền", "Ghi chú"};
            for (String h : headers) {
                table.addHeaderCell(new Cell().add(new Paragraph(h).setFont(fontBold).setFontSize(9).setBold()));
            }

            int stt = 1;
            for (ServiceTicket st : serviceTickets) {
                Service svc = ServiceDAO.getInstance().selectById(st.getServiceID());
                String svcName = (svc != null) ? svc.getName() : st.getServiceID();
                String unit = (svc != null) ? svc.getUnit() : "";
                String pricePerUnit = (svc != null) ? String.format("%.0f", svc.getPricePerUnit()) : "";
                table.addCell(new Cell().add(new Paragraph(String.valueOf(stt++)).setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(st.getDate() != null ? st.getDate().toString() : "").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(svcName).setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(unit).setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(pricePerUnit).setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(st.getQuantity() != null ? String.format("%.1f", st.getQuantity()) : "").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(st.getTotalAmount() != null ? String.format("%.0f", st.getTotalAmount()) : "").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(st.getNote() != null ? st.getNote() : "").setFont(font).setFontSize(9)));
            }
            for (ViolationTicket vt : violationTickets) {
                Violation v = ViolationDAO.getInstance().selectById(vt.getViolationID());
                String vName = (v != null) ? v.getName() : vt.getViolationID();
                table.addCell(new Cell().add(new Paragraph(String.valueOf(stt++)).setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(vt.getDate() != null ? vt.getDate().toString() : "").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(vName).setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph("").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph("").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph("1").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(vt.getPrice() != null ? String.format("%.0f", vt.getPrice()) : "").setFont(font).setFontSize(9)));
                table.addCell(new Cell().add(new Paragraph(vt.getNote() != null ? vt.getNote() : "").setFont(font).setFontSize(9)));
            }

            table.addCell(new Cell(1, 6).add(new Paragraph("TỔNG:").setFont(fontBold).setBold().setFontSize(10)));
            table.addCell(new Cell().add(new Paragraph(bill.getTotalPayment() != null ? String.format("%.0f", bill.getTotalPayment()) : "").setFont(fontBold).setBold().setFontSize(10)));
            table.addCell(new Cell().add(new Paragraph("VND").setFont(fontBold).setBold().setFontSize(10)));

            document.add(table);
            document.add(new Paragraph("\nNgày in: " + java.time.LocalDate.now()).setFont(font).setFontSize(10));
            String managerName = (facility != null) ? facilityName : "INNOSpace";
            document.add(new Paragraph("                                                                        Quản lý " + managerName + "\n"
                    + "                                                                              (ký tên)").setFont(font).setFontSize(10));

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
