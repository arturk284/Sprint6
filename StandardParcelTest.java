import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StandardParcelTest {
    @Test
    void testStandardParcelCost() {
        // Создаем обычную посылку: вес 5 кг, базовая цена 2
        StandardParcel standard = new StandardParcel("Книги", 5, "Москва", 1);

        // Ожидаем: 5 * 2 = 10
        Assertions.assertEquals(10, standard.calculateDeliveryCost(), "Стоимость стандартной посылки рассчитана неверно");
    }
    @Test
    void testZeroWeightCost() {
        // Проверка граничного случая: нулевой вес
        StandardParcel empty = new StandardParcel("Пустота", 0, "Адрес", 1);
        Assertions.assertEquals(0, empty.calculateDeliveryCost(), "Стоимость при нулевом весе должна быть 0");
    }
}
