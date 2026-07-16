package csuninth;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new ThreadA());
        Thread t2 = new Thread(new TaskB());
        t1.start();  // 必须先启动线程
        t2.start();  // 必须先启动线程
        try{t1.join();t2.join();}
        catch(Exception e){throw new RuntimeException(e);}
        System.out.println("main finished");
    }
}