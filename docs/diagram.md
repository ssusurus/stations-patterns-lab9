# Диаграмма классов (Вариант 1)

classDiagram
    class Config {
        -static Config instance
        -Config()
        +static getInstance() Config
    }
    note for Config "Одиночка: единственный экземпляр"

    class StationFactory {
        +create(type, name, tracks) Station
    }
    class Station {
        +getName()
        +getTracks()
    }
    class PassengerStation
    class FreightStation

    StationFactory --> Station : создаёт (Фабрика - Продукт)
    Station <|-- PassengerStation
    Station <|-- FreightStation
