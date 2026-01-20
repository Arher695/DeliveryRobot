import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Main {

    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();
    public static final int THREADS = 1000;
    public static final String LETTERS = "RLRFR";
    public static final int ROUTE_LENGTH = 100;

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < THREADS; i++) {
            new Thread(() -> {
                String route = generateRoute(LETTERS, ROUTE_LENGTH);
                //System.out.println(route);
                int countR = (int) route.chars().filter(c -> c == 'R').count();

                synchronized (sizeToFreq) {
                    if (sizeToFreq.containsKey(countR)) {
                        sizeToFreq.put(countR, sizeToFreq.get(countR) + 1);
                    } else {
                        sizeToFreq.put(countR, 1);
                    }
                }
            }).start();

        }

        int maxCount = maxCount();
        othersCount(maxCount);

    }

    private static void othersCount(int maxCount) {
        System.out.println("\nДругие повторения:");
        for (int i : sizeToFreq.keySet()) {
            if (i == maxCount) {
                continue;
            }
            System.out.println("Частота других повторений  " + i + " (встретилось " + sizeToFreq.get(i) + " раз(а))");
        }
    }

    private static int maxCount() {
        Map.Entry<Integer, Integer> max = sizeToFreq.entrySet()
                .stream()
                .max(Map.Entry.comparingByKey())
                .get();
        System.out.printf("Самое частое количество повторений %d (встретилось %d раз)", max.getKey(), max.getValue());
        return max.getKey();
    }


    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));

        }
        return route.toString();
    }
}


