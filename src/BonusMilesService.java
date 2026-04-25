public class BonusMilesService {
    public int calculate(int price) {
        // Расчёт количества миль
        int miles = price / 20;
        return miles;
    }
}
