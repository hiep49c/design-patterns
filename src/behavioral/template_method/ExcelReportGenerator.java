package behavioral.template_method;

import java.util.List;

/** Concrete Class - Tạo báo cáo Excel */
public class ExcelReportGenerator extends ReportGenerator {

    @Override
    protected String getReportType() {
        return "Excel";
    }

    @Override
    protected String formatData(List<String> data) {
        System.out.println("  Bước 3: Format dữ liệu sang Excel (tạo bảng, cột, hàng)");
        StringBuilder sb = new StringBuilder();
        sb.append("| STT | Nội dung              |\n");
        sb.append("|-----|-----------------------|\n");
        for (int i = 0; i < data.size(); i++) {
            sb.append("| ").append(i + 1).append("   | ").append(data.get(i)).append(" |\n");
        }
        return sb.toString();
    }

    @Override
    protected void exportReport(String content) {
        System.out.println("  Bước 4: Xuất file report.xlsx");
        System.out.println("  Nội dung:\n" + content);
    }

    /** Override hook: Excel không cần gửi thông báo */
    @Override
    protected boolean shouldNotify() {
        return false;
    }
}
