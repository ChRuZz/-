class SumThread extends Thread {
    private int start;
    private int end;
    private long partialSum;

    public SumThread(int start, int end) {
        this.start = start;
        this.end = end;
        this.partialSum = 0;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            partialSum += i;
        }
    }

    public long getPartialSum() {
        return partialSum;
    }
}

public class Compute {
    public static void main(String[] args) throws InterruptedException {
        int total = 10000;
        int threadCount = 4; // 使用4个线程
        int chunkSize = total / threadCount;

        SumThread[] threads = new SumThread[threadCount];

        // 创建并启动线程
        for (int i = 0; i < threadCount; i++) {
            int start = i * chunkSize + 1;
            int end = (i == threadCount - 1) ? total : (i + 1) * chunkSize;
            threads[i] = new SumThread(start, end);
            threads[i].start();
        }

        // 等待所有线程完成并汇总结果
        long Sum = 0;
        for (int i = 0; i < threadCount; i++) {
            threads[i].join();
            Sum += threads[i].getPartialSum();
        }

        System.out.println(Sum);
        
    }
}