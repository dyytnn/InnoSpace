package com.innospace.app;

import BUS.ServiceTicketBUS;

public class GeneratePDF {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: GeneratePDF <monthlyRentBillID> <outputDir>");
            System.out.println("Example: GeneratePDF MRB1 /mnt/sdb2/DuyTan/PTTK/Nhom1");
            System.exit(1);
        }
        String billID = args[0];
        String outputDir = args[1];
        System.out.println("Generating invoice PDF for: " + billID);
        ServiceTicketBUS.getInstance().exportMonthlyBillPDF(outputDir, billID);
        System.out.println("Done! File: " + outputDir + "/HoaDon_" + billID + ".pdf");
    }
}
