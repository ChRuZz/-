public class BirthdayParadox {
    public static void main(String[] args) {
        int nTrial = 10000;  // 实验次数
        int nDay = 365;
        long total = 0;

        for (int i = 0; i < nTrial; i++) {
            int[] data = new int[nDay];
            int count = 0;

            while (true) {
                count++;
                int randomDay = (int)(Math.random() * nDay);
                if (data[randomDay] == 1) {
                    total += count;
                    break;
                }
                data[randomDay] += 1;
            }
        }

        double average = (double) total / nTrial;
        System.out.println(average);
    }
}