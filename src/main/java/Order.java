/** Заказ билетов. */
public class Order {
  private final int items;

  public Order(int items) throws EmptyOrderException {
    if (items <= 0) {
      throw new EmptyOrderException("Количество билетов должно быть больше нуля.");
    }
    this.items = items;
  }

  public int getItems() {

    return items;
  }
}
