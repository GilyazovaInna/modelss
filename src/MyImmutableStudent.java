public final class MyImmutableStudent {
    private final String name;
    private final Address address;

    public MyImmutableStudent(String name, Address address) {
        this.name = name;
        // Защитное копирование: создаем новый объект,
        // чтобы не зависеть от того, что передали снаружи
        this.address = new Address(address.getCity());
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        // Возвращаем копию, чтобы никто не изменил
        // внутренний адрес нашего студента
        return new Address(address.getCity());
    }

    @Override
    public String toString() {
        return "Студент: " + name + ", Город: " + address;
    }
}