package behavioral.template_method;

import java.util.List;

/**
 * Abstract Class - Bộ tạo báo cáo
 *
 * TEMPLATE METHOD: generateReport() định nghĩa khung thuật toán.
 * Các bước abstract để subclass tùy chỉnh.
 * Các bước chung được implement sẵn.
 */
public abstract class ReportGenerator {

    /**
     * TEMPLATE METHOD - Khung thuật toán cố định
     * Thứ tự các bước KHÔNG thể thay đổi (final method)
     */
    public final void generateReport() {
        System.out.println("╔══ Bắt đầu tạo báo cáo " + getReportType() + " ══╗\n");

        // Bước 1: Thu thập dữ liệu (chung cho mọi loại)
        List<String> data = collectData();

        // Bước 2: Xử lý dữ liệu (chung)
        List<String> processedData = processData(data);

        // Bước 3: Format dữ liệu (MỖI LOẠI KHÁC NHAU)
        String formattedContent = formatData(processedData);

        // Bước 4: Xuất file (MỖI LOẠI KHÁC NHAU)
        exportReport(formattedContent);

        // Bước 5 (Hook): Gửi thông báo (tùy chọn - subclass có thể override)
        if (shouldNotify()) {
            sendNotification();
        }

        System.out.println("\n╚══ Hoàn thành! ══╝\n");
    }

    // ========================================================================
    // Các bước CHUNG - implement sẵn
    // ========================================================================

    /** Bước 1: Thu thập dữ liệu (giả lập) */
    protected List<String> collectData() {
        System.out.println("  Bước 1: Thu thập dữ liệu từ database...");
        return List.of("Doanh thu: 500tr", "Chi phí: 200tr", "Lợi nhuận: 300tr");
    }

    /** Bước 2: Xử lý dữ liệu */
    protected List<String> processData(List<String> data) {
        System.out.println("  Bước 2: Xử lý " + data.size() + " bản ghi...");
        return data;
    }

    /** Bước 5 (Hook): Gửi thông báo - mặc định có gửi */
    protected void sendNotification() {
        System.out.println("  Bước 5: Gửi email thông báo báo cáo đã sẵn sàng");
    }

    // ========================================================================
    // Các bước ABSTRACT - subclass PHẢI implement
    // ========================================================================

    /** Loại báo cáo */
    protected abstract String getReportType();

    /** Bước 3: Format dữ liệu theo định dạng cụ thể */
    protected abstract String formatData(List<String> data);

    /** Bước 4: Xuất file */
    protected abstract void exportReport(String content);

    // ========================================================================
    // HOOK METHOD - subclass CÓ THỂ override (không bắt buộc)
    // ========================================================================

    /** Hook: có gửi thông báo không? Mặc định: có */
    protected boolean shouldNotify() {
        return true;
    }
}
