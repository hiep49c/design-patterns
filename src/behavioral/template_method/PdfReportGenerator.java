package behavioral.template_method;

import java.util.List;

/** Concrete Class - Tạo báo cáo PDF */
public class PdfReportGenerator extends ReportGenerator {

    @Override
    protected String getReportType() {
        return "PDF";
    }

    @Override
    protected String formatData(List<String> data) {
        System.out.println("  Bước 3: Format dữ liệu sang PDF (thêm header, footer, page number)");
        StringBuilder sb = new StringBuilder();
        sb.append("[PDF Header]\n");
        for (String item : data) {
            sb.append("  • ").append(item).append("\n");
        }
        sb.append("[PDF Footer - Trang 1/1]");
        return sb.toString();
    }

    @Override
    protected void exportReport(String content) {
        System.out.println("  Bước 4: Xuất file report.pdf");
        System.out.println("  Nội dung:\n" + content);
    }
}
