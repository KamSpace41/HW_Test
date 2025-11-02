import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompanyTest {

    @Test
    public void testShiftMoney() {
        // Тест на корректное добавление доходов и расходов
        Company company = new Company("TestCompany", new SixPercent());


        company.shiftMoney(10000);
        assertEquals(10000, company.debit);
        assertEquals(0, company.credit);


        company.shiftMoney(-5000);
        assertEquals(10000, company.debit);
        assertEquals(5000, company.credit);


        company.shiftMoney(2000);
        assertEquals(12000, company.debit);
        assertEquals(5000, company.credit);
    }

    @Test
    public void testTaxCalculations() {
        // Тест на расчет налогов с разными системами налогообложения
        Company company = new Company("TestCompany", new SixPercent());


        company.shiftMoney(100000);
        company.shiftMoney(-20000);

        int tax6percent = company.taxSystem.calcTaxFor(company.debit, company.credit);
        assertEquals(6000, tax6percent);


        company.setTaxSystem(new FifteenPercent());
        int tax15percent = company.taxSystem.calcTaxFor(company.debit, company.credit);
        assertEquals(12000, tax15percent); // 15% от (100000 - 20000) = 12000
    }

    @Test
    public void testNegativeProfit() {
        // Тест на случай, когда расходы превышают доходы
        Company company = new Company("TestCompany", new FifteenPercent());


        company.shiftMoney(5000);
        company.shiftMoney(-15000);


        int tax = company.taxSystem.calcTaxFor(company.debit, company.credit);
        assertEquals(0, tax);


        company.setTaxSystem(new SixPercent());
        int tax6percent = company.taxSystem.calcTaxFor(company.debit, company.credit);
        assertEquals(300, tax6percent); // 6% от 5000 = 300
    }
}