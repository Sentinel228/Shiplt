import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;


public class DeliveryAppTest {


    @Test
    public void standardParcelsCost(){
        StandardParcel parcel1 = new StandardParcel("Молоко", 12, "Коммунаров 10",
                2, 2);
        StandardParcel parcel2 = new StandardParcel("Хлеб", 1, "Ленинская 28",
                5, 2);
        List<Parcel> allParcels = new ArrayList<>();
        allParcels.add(parcel1);
        allParcels.add(parcel2);
        int result = DeliveryApp.calculateCosts(allParcels);

        assertEquals(26, result);

    }



    @Test
    public void perishableParcelsCost(){
        PerishableParcel parcel1 = new PerishableParcel("Молоко", 12, "Коммунаров 10",
                2, 12, 4);
        PerishableParcel parcel2 = new PerishableParcel("Хлеб", 1, "Ленинская 28",
                5, 4, 4);
        List<Parcel> allParcels = new ArrayList<>();
        allParcels.add(parcel1);
        allParcels.add(parcel2);
        int result = DeliveryApp.calculateCosts(allParcels);

        assertEquals(52, result);
    }

    @Test
    public void fragileParcelsCost(){
        FragileParcel parcel1 = new FragileParcel("Молоко", 12, "Коммунаров 10",
                2,  3);
        FragileParcel parcel2 = new FragileParcel("Хлеб", 1, "Ленинская 28",
                5,  3);
        List<Parcel> allParcels = new ArrayList<>();
        allParcels.add(parcel1);
        allParcels.add(parcel2);
        int result = DeliveryApp.calculateCosts(allParcels);

        assertEquals(39, result);
    }

    @Test
    public void checkIsExpiredMethod(){
        PerishableParcel parcel = new PerishableParcel("Молоко", 12, "Коммунаров 10",
                2, 12, 4);

        assertFalse(parcel.isExpired(13));
        assertFalse(parcel.isExpired(14));
        assertTrue(parcel.isExpired(15));
    }

    @Test
    public void checkAddNewParselIntoTheBox(){
        ParcelBox<StandardParcel> standardBox = new ParcelBox<>(15);
        StandardParcel parcel1 = new StandardParcel("Молоко", 14, "Коммунаров 10",
                1, 2);
        StandardParcel parcel2 = new StandardParcel("Хлеб", 1, "Ленинская 28",
                1, 2);
        StandardParcel parcel3 = new StandardParcel("Хлеб", 1, "Ленинская 28",
                1, 2);
        assertTrue(standardBox.addParcel(parcel1));
        assertTrue(standardBox.addParcel(parcel2));
        assertFalse(standardBox.addParcel(parcel3));
    }

}
