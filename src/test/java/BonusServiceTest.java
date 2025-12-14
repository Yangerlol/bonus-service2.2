import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BonusServiceTest {

    // 1. Зарегистрирован + бонус меньше лимита (из задания)
    @Test
    void shouldCalculateForRegisteredAndUnderLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1000;
        boolean registered = true;
        long expected = 30; // 3% от 1000 = 30

        // вызываем целевой метод:
        long actual = service.calculate(amount, registered);

        // производим проверку:
        assertEquals(expected, actual);
    }

    // 2. Зарегистрирован + бонус больше лимита (из задания)
    @Test
    void shouldCalculateForRegisteredAndOverLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1_000_000;
        boolean registered = true;
        long expected = 500; // лимит 500

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }

    // 3. НЕ зарегистрирован + бонус меньше лимита (НОВЫЙ ТЕСТ)
    @Test
    void shouldCalculateForUnregisteredAndUnderLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1000;
        boolean registered = false;
        long expected = 10; // 1% от 1000 = 10

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }

    // 4. НЕ зарегистрирован + бонус больше лимита (НОВЫЙ ТЕСТ)
    @Test
    void shouldCalculateForUnregisteredAndOverLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1_000_000;
        boolean registered = false;
        long expected = 500; // лимит 500

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }
}