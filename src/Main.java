public class Main {
    public static void main(String[] args) {
        // 1. Создаем город
        Address moscow = new Address("Москва");

        // 2. Создаем "неизменяемого" студента
        MyImmutableStudent student = new MyImmutableStudent("Иван", moscow);
        System.out.println("1. Только создали: " + student);

        // 3. ПРОВЕРКА №1: Пробуем изменить старый объект moscow
        moscow.setCity("Питер");
        System.out.println("2. Изменили первый адрес: " + student);
        // Должна остаться Москва!

        // 4. ПРОВЕРКА №2: Пробуем вытащить адрес у студента и изменить его
        Address stolenAddress = student.getAddress();
        stolenAddress.setCity("Казань");
        System.out.println("3. Изменили украденный адрес: " + student);
        // Должна снова остаться Москва!
    }
}