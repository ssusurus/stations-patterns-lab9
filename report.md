# Отчёт по лабораторной работе №5 (Вариант 1)

## 1. Поиск шаблонов проектирования

### Singleton (Одиночка) — класс Config
Фрагмент кода:
    private Config() { ... }
    public static Config getInstance() { ... }
Признак: конструктор закрытый (private), а доступ к объекту — через статический getInstance().
Зачем нужен: чтобы настройки программы были одни на всю программу, а не создавались заново в каждом месте.

### Factory (Фабрика) — класс StationFactory
Фрагмент кода:
    public Station create(StationType type, String name, int tracks) {
        switch (type) { ... }
    }
Признак: есть метод create(...), который по параметру (типу) решает, какой объект создать.
Зачем нужен: вызывающий код не думает, как создавать станцию — просто говорит «сделай мне станцию типа X».

### Observer (Наблюдатель) — StationRegistry и StationListener
Фрагмент кода:
    private final List<StationListener> listeners = new ArrayList<>();
    public void subscribe(StationListener l) { listeners.add(l); }
    // при добавлении станции: for (StationListener l : listeners) l.onStationAdded(s);
Признак: есть список подписчиков, метод subscribe() и цикл, который всех оповещает.
Зачем нужен: когда в реестр добавляют станцию, все подписчики автоматически узнают об этом.

### Strategy (Стратегия) — TariffStrategy и его реализации
Фрагмент кода:
    public interface TariffStrategy { double calculate(...); }
    public class StandardTariff implements TariffStrategy { ... }
    public class DiscountTariff implements TariffStrategy { ... }
Признак: интерфейс с одним методом и несколько классов, которые его реализуют по-разному.
Зачем нужен: можно подменить способ расчёта тарифа, не меняя код, который его вызывает.

## 2. Вывод
Замена цепочки if шаблоном Strategy убрала необходимость править ReportPrinter при добавлении нового формата. Теперь markdown — это отдельный класс и одна строка регистрации в Map. Цепочка if росла бы с каждым форматом, и её легко было бы сломать. Старые тесты прошли без изменений, значит поведение программы сохранилось. Strategy сделала код открытым для расширения, но закрытым для изменения.
