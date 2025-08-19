public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        int myPayment = service.calculate(1_000_000, 9.99, 12);
        int myPayment2 = service.calculate(1_000_000, 9.99, 24);
        int myPayment3 = service.calculate(1_000_000, 9.99, 36);
        System.out.println(myPayment);
        System.out.println(myPayment2);
        System.out.println(myPayment3);
    }
}
/*
В этой задаче мы считаем, что пользователь вводит корректные значения входных данных.

Вам поручили написать кредитный калькулятор, который считает как на сайте. Но формулы,
естественно, не дали.

Вам нужно провести небольшой анализ и написать свой CreditPaymentService, который умеет
рассчитывать ежемесячный платёж (см. аннуитетный платёж).

Параметры, их количество, типы, а также формулу вам необходимо определить самим.

Обратите внимание: на тех же данных ваш сервис должен считать так же.

Чтобы это продемонстрировать, в Main создайте объект и три раза вызовите его метод calculate.
Результаты каждого вызова выводите в консоль.

Скриншоты для решения задачи. Важно: это не реальный сервис.
 */