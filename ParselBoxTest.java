import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class ParcelBoxTest {

    @Test
    @DisplayName("Стандартный успех: добавление посылки, когда места много")
    void shouldAddParcelWhenPlentyOfSpace() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(50);
        StandardParcel p1 = new StandardParcel(10, "Книги");

        box.addParcel(p1);

        assertEquals(1, box.getAllParcels().size());
        assertTrue(box.getAllParcels().contains(p1));
    }

    @Test
    @DisplayName("Стандартный отказ: вес посылки больше лимита коробки")
    void shouldRejectParcelOverLimit() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel heavy = new StandardParcel(11, "Гантеля");

        box.addParcel(heavy);

        assertTrue(box.getAllParcels().isEmpty(), "Список должен быть пустым");
    }

    @Test
    @DisplayName("Граничный случай: вес посылки равен максимально допустимому")
    void shouldAddParcelWithExactMaxWeight() {
        int maxWeight = 30;
        ParcelBox<StandardParcel> box = new ParcelBox<>(maxWeight);
        StandardParcel perfectMatch = new StandardParcel(maxWeight, "Точный вес");

        box.addParcel(perfectMatch);

        assertEquals(1, box.getAllParcels().size(), "Посылка весом ровно в лимит должна добавиться");
    }
}
