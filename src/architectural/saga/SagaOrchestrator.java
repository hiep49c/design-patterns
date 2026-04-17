package architectural.saga;

import java.util.ArrayList;
import java.util.List;

/**
 * SAGA ORCHESTRATOR - Bộ điều phối Saga
 *
 * Thực hiện từng bước theo thứ tự.
 * Nếu bước nào thất bại → compensate TẤT CẢ các bước đã thành công
 * theo thứ tự NGƯỢC LẠI.
 */
public class SagaOrchestrator {

    private final List<SagaStep> steps = new ArrayList<>();

    /** Thêm bước vào saga */
    public void addStep(SagaStep step) {
        steps.add(step);
    }

    /**
     * Thực thi toàn bộ saga
     * @return true nếu tất cả bước thành công, false nếu có bước thất bại
     */
    public boolean execute() {
        List<SagaStep> completedSteps = new ArrayList<>();

        for (int i = 0; i < steps.size(); i++) {
            SagaStep step = steps.get(i);
            System.out.println("\n══ Bước " + (i + 1) + "/" + steps.size()
                    + ": " + step.getName() + " ══");

            boolean success = step.execute();

            if (success) {
                completedSteps.add(step);
            } else {
                // THẤT BẠI → Compensate tất cả bước đã hoàn thành (ngược lại)
                System.out.println("\n⚠️  Bước " + (i + 1) + " THẤT BẠI!");
                System.out.println("🔄 Bắt đầu compensate " + completedSteps.size()
                        + " bước đã hoàn thành...\n");

                // Compensate theo thứ tự NGƯỢC
                for (int j = completedSteps.size() - 1; j >= 0; j--) {
                    SagaStep completedStep = completedSteps.get(j);
                    System.out.println("── Compensate: " + completedStep.getName() + " ──");
                    completedStep.compensate();
                }

                System.out.println("\n❌ Saga THẤT BẠI - Đã rollback tất cả.");
                return false;
            }
        }

        System.out.println("\n✅ Saga THÀNH CÔNG - Tất cả " + steps.size() + " bước hoàn thành!");
        return true;
    }
}
