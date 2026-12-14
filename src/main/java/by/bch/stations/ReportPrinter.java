package by.bch.stations;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportPrinter {

    private final Map<String, ReportFormat> formats = new HashMap<>();

    public ReportPrinter() {
        formats.put("text", new TextFormat());
        formats.put("csv",  new CsvFormat());
        formats.put("html", new HtmlFormat());
        formats.put("markdown", new MarkdownFormat());
    }

    public String print(List<Station> stations, String format) {
        ReportFormat f = formats.get(format);
        if (f == null) {
            throw new IllegalArgumentException("Неизвестный формат: " + format);
        }
        return f.format(stations);
    }
}
