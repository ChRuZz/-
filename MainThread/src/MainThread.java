//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
class MyThread extends Thread {
    int[] results;
    int start;
    int end;

    public MyThread(int[] results, int start, int end) {
        this.results = results;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i < end; i++) {
            results[i] = -i;
        }
    }
}

public class MainThread {
    public static void main(String[] args) throws InterruptedException {
        int[] tasks = new int[10];
        Thread t1 = new MyThread(tasks, 0, 5);
        Thread t2 = new MyThread(tasks, 5, 10);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        for (int i = 0; i < 10; i++) {
            System.out.println(tasks[i]);
        }
    }
}