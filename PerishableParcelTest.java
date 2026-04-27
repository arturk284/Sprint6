import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PerishableParcelTest {
    @Test
    void testPerishableParcelCost() {
        // Создаем скоропортящуюся посылку: вес 2 кг, базовая цена 3
        PerishableParcel perishable = new PerishableParcel("Цветы", 2, "Питер", 1, 3);

        // Ожидаем 2 * 3 = 6)
        Assertions.assertEquals(6, perishable.calculateDeliveryCost(), "Стоимость скоропортящейся посылки должна учитывать тариф");
    }

    @Test
    void testZeroWeightCost() {
        // Проверка граничного случая: нулевой вес
        PerishableParcel empty = new PerishableParcel("Пустота", 0, "Адрес", 1, 3);
        Assertions.assertEquals(0, empty.calculateDeliveryCost(), "Стоимость при нулевом весе должна быть 0");
    }

    @Test
    void testIsExpired() {
        // 1. Посылка еще годна (daysSinceSent < timeToLive)
        PerishableParcel freshParcel = new PerishableParcel(3, 10);
        Assertions.assertFalse(freshParcel.isExpired(), "Посылка должна быть годной");

        // 2. Граничный случай (daysSinceSent == timeToLive)
        PerishableParcel edgeParcel = new PerishableParcel(10, 10);
        Assertions.assertFalse(edgeParcel.isExpired(), "При равенстве дней посылка еще не испорчена");

        // 3. Посылка испортилась (daysSinceSent > timeToLive)
        PerishableParcel spoiledParcel = new PerishableParcel(11, 10);
        Assertions.assertTrue(spoiledParcel.isExpired(), "Посылка должна быть испорченной");
    }
}
