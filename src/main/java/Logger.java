import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

/** Журнал успешных операций. */
public class Logger {
  private final Path path;

  public Logger(Path path) {
    this.path = path;
  }

  public void log(String message) throws IOException {
    Files.writeString(
        path,
        LocalDateTime.now() + " | " + message + System.lineSeparator(),
        StandardCharsets.UTF_8,
        StandardOpenOption.CREATE,
        StandardOpenOption.APPEND);
  }
}
