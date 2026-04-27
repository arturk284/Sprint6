import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class FragileParcelTest {

    @Test
    void testFragileParcelCost() {
        // Создаем хрупкую посылку: вес 2 кг, базовая цена 4
        FragileParcel fragile = new FragileParcel("Зеркало", 2, "Уфа", 2 );

        // Ожидаем 2 * 3 = 6)
        Assertions.assertEquals(6, fragile.calculateDeliveryCost(), "Стоимость скоропортящейся посылки должна учитывать тариф");
    }

    @Test
    void testZeroWeightCost() {
        // Проверка граничного случая: нулевой вес
        FragileParcel empty = new FragileParcel("Пустота", 0, "Адрес", 1);
        Assertions.assertEquals(0, empty.calculateDeliveryCost(), "Стоимость при нулевом весе должна быть 0");
    }
}
