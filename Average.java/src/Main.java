//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        int sum = 0;
        int count = 0;
        while (!StdIn.isEmpty()) {
            // read from input stream
            int value = StdIn.readInt();
            // your program...
            sum=sum + value;
            count++;
        }
        double avg = 1.0*sum/count;

        StdOut.println(avg);
    }
}