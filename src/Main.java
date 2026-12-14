public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();

        catalog.add(new Course("JAVA1", "Основы Java", "Иванов", 5, 120));
        catalog.add(new Course("JAVA2", "Stream API", "Иванов", 3, 45));
        catalog.add(new Course("DB1", "Базы данных", "Петрова", 5, 80));
        catalog.add(new Course("ALG1", "Алгоритмы", "Сидоров", 7, 95));
        catalog.add(new Course("WEB1", "Веб-разработка", "Иванов", 4, 70));
        catalog.add(new Course("OS1", "Операционные системы", "Петрова", 3, 60));

        System.out.println("Все курсы:");
        for (Course c : catalog.getAll()) {
            System.out.println(c);
        }

        System.out.println();
        System.out.println("Поиск DB1: " + catalog.findByCode("DB1"));
        System.out.println("Поиск НеСуществует: " + catalog.findByCode("НеСуществует"));

        System.out.println();
        System.out.println("Курсы Иванова: " + catalog.titlesByTeacher("Иванов"));

        System.out.println();
        System.out.println("Группировка по кредитам:");
        System.out.println(catalog.groupByCredits());

        System.out.println();
        System.out.println("Удаление OS1: " + catalog.remove("OS1"));
        System.out.println("Удаление OS1 ещё раз: " + catalog.remove("OS1"));
        System.out.println("Курсов осталось: " + catalog.getAll().size());

        System.out.println();
        try {
            new Course("BAD1", "Плохой курс", "Иванов", 15, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            catalog.add(new Course("JAVA1", "Дубликат", "Иванов", 2, 5));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}