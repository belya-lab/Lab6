import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class OrderTest {
  private final OrderService service = new OrderService();

  @Test
  void validOrder() throws EmptyOrderException {
    assertEquals(3, service.newOrder("3").getItems());
  }

  @Test
  void invalidOrder() {
    assertThrows(EmptyOrderException.class, () -> service.newOrder("0"));
    assertThrows(EmptyOrderException.class, () -> service.newOrder("-1"));
  }

  @Test
  void validTable() {
    assertEquals(7, service.parseTable(" 7 "));
  }

  @Test
  void invalidFormat() {
    IllegalArgumentException error =
        assertThrows(IllegalArgumentException.class, () -> service.parseTable("abc"));
    assertInstanceOf(NumberFormatException.class, error.getCause());
    assertThrows(IllegalArgumentException.class, () -> service.parseTable("0"));
  }

  @Test
  void logAppends(@TempDir Path directory) throws IOException {
    Path file = directory.resolve("log.txt");
    Logger logger = new Logger(file);
    logger.log("Заказ создан");
    logger.log("Столик 7");
    String content = Files.readString(file, StandardCharsets.UTF_8);
    assertTrue(content.contains("Заказ создан"));
    assertTrue(content.contains("Столик 7"));
    assertEquals(2, Files.readAllLines(file, StandardCharsets.UTF_8).size());
  }
}
