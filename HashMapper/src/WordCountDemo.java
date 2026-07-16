import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 统计字符串中每个单词的出现次数
 */
public class WordCountDemo {
    public static void main(String[] args) {
        // 1. 读取用户输入的字符串
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入包含多个单词的字符串（单词用空格分隔）：");
        String input = scanner.nextLine();
        scanner.close();

        // 2. 分割字符串为单词数组（按空格分割，处理多个连续空格的情况）
        String[] words = input.trim().split("\\s+");

        // 3. 用HashMap存储单词及其出现次数
        Map<String, Integer> wordCountMap = new HashMap<>();
        for (String word : words) {
            // 若单词已存在，次数+1；若不存在，初始化为1
            wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
        }

        // 4. 输出统计结果
        System.out.println("单词出现次数统计结果：");
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            System.out.println(entry.getKey() + "：" + entry.getValue() + "次");
        }
    }
}