public class TaskThree {

    // 3. Задача: использование volatile
    // Условие задачи: Создайте поток, который бесконечно увеличивает счетчик.
    // В основном потоке через 2 секунды установите флаг stop = true, чтобы остановить поток.

    private static int counter;
    private static volatile boolean stop = false;

    static void main() throws InterruptedException {

        Thread t1 = new Thread(() -> {
            while (!stop) counter++;
        });

        t1.start();
        Thread.sleep(2000);
        stop = true;
        System.out.println(counter);

    }
}
