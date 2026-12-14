package by.bch.stations;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MarkdownFormatTest {
    @Test
    void markdownFormatContainsStationWithTracks() {
        // Создаем тестовую станцию (Речица, тип не важен, 8 путей)
        Station station = new Station("Речица", StationType.FREIGHT, 8);
        String result = new MarkdownFormat().format(List.of(station));
        
        // Проверяем, что строка выглядит как "- Речица (8 путей)"
        assertTrue(result.contains("- Речица (8 путей)"));
    }
}
