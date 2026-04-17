package behavioral.template_method;

/**
 * DEMO - Minh họa Template Method Pattern
 *
 * Chạy class này để thấy:
 * 1. Cùng quy trình generateReport() nhưng kết quả khác nhau
 * 2. PDF có gửi thông báo, Excel thì không (hook method)
 * 3. Thứ tự các bước luôn giống nhau (template method là final)
 */
public class TemplateMethodDemo {

    public static void main(String[] args) {
        System.out.println("=== TEMPLATE METHOD PATTERN DEMO ===\n");

        // Tạo báo cáo PDF
        System.out.println(">>> Tạo báo cáo PDF:");
        ReportGenerator pdfReport = new PdfReportGenerator();
        pdfReport.generateReport();

        // Tạo báo cáo Excel
        System.out.println(">>> Tạo báo cáo Excel:");
        ReportGenerator excelReport = new ExcelReportGenerator();
        excelReport.generateReport();
    }
}
