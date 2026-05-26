package behavioral.templatemethod.example2;

public class Main {
    public static void main(String[] args) {
        DataProcessor csvProcessor = new CSVDataProcessor();
        csvProcessor.process("CSV data");
        System.out.println();

        DataProcessor jsonProcessor = new JSONDataProcessor();
        jsonProcessor.process("JSON data");
        System.out.println();

        jsonProcessor.process("XML data");
        System.out.println();
    }
}
