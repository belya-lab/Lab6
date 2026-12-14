/** Создание заказов и разбор входных данных. */
public class OrderService {
  public Order newOrder(String input) throws EmptyOrderException {
    return new Order(parseNumber(input));
  }

  public int parseTable(String input) {
    int table = parseNumber(input);
    if (table <= 0) {
      throw new IllegalArgumentException("Номер столика должен быть больше нуля.");
    }
    return table;
  }

  private int parseNumber(String input) {
    if (input == null) {
      throw new IllegalArgumentException("Число не задано.");
    }
    try {
      return Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Введите целое число: " + input, e);
    }
  }
}
