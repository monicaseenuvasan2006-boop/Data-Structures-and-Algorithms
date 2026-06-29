package Financial_Forecasting;

public class FinancialApplication {

    public static void main(String[] args) {

        FinancialForecast forecast = new FinancialForecast();

        double futureValue =
                forecast.futureValue(10000, 0.10, 5);

        System.out.println("Future Value = " + futureValue);

    }

}