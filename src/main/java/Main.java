import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

/** Консольное меню практической работы. */
public class Main {
  public static void main(String[] args) {
    OrderService service = new OrderService();
    Logger logger = new Logger(Path.of("log.txt"));
    boolean debug = false;

    try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
      while (true) {
        System.out.println("\nКоманды: newOrder, parseTable, debug, exit");
        System.out.print("Введите команду: ");
        if (!scanner.hasNextLine()) {
          break;
        }
        String command = scanner.nextLine().trim();
        try {
          switch (command) {
            case "newOrder":
              System.out.print("Количество билетов: ");
              if (!scanner.hasNextLine()) {
                return;
              }
              Order order = service.newOrder(scanner.nextLine());
              logger.log("newOrder: items=" + order.getItems());
              System.out.println("Заказ создан: " + order.getItems());
              break;
            case "parseTable":
              System.out.print("Номер столика: ");
              if (!scanner.hasNextLine()) {
                return;
              }
              int table = service.parseTable(scanner.nextLine());
              logger.log("parseTable: table=" + table);
              System.out.println("Номер столика: " + table);
              break;
            case "debug":
              debug = !debug;
              System.out.println("Debug: " + debug);
              break;
            case "exit":
              System.out.println("Программа завершена.");
              return;
            default:
              System.out.println("Неизвестная команда.");
          }
        } catch (EmptyOrderException | IllegalArgumentException | IOException e) {
          System.out.println("Ошибка: " + e.getMessage());
          if (debug) {
            e.printStackTrace(System.out);
          }
        }
      }
    }
  }
}
