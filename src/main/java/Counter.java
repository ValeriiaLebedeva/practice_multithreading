public class Counter {

    // 4. Задача: использование synchronized
    // Условие задачи: Напишите класс Counter с методом increment, увеличивающим значение счётчика.
    // Создайте два потока, каждый из которых вызывает increment() 1000 раз. Обеспечьте правильную работу с помощью synchronized.

    private int counter;

    public int getCounter() {
        return counter;
    }

    public synchronized void increment() {
        counter++;
    }

}
