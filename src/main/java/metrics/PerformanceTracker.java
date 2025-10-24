package metrics;

public class PerformanceTracker {
    private long operations = 0;
    private long startNs = 0;
    private long elapsedMs = 0;

    // Начало измерения времени
    public void start() {
        startNs = System.nanoTime();
    }

    // Остановка таймера
    public void stop() {
        elapsedMs = (System.nanoTime() - startNs) / 1_000_000;
    }

    // Сброс
    public void reset() {
        operations = 0;
        elapsedMs = 0;
        startNs = 0;
    }

    // Увеличение счётчика операций
    public void incOps() {
        operations++;
    }

    public void incOps(int count) {
        operations += count;
    }

    // Получить значения
    public long getOperations() {
        return operations;
    }

    public long getElapsedMs() {
        return elapsedMs;
    }
}
