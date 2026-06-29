package Financial_Forecasting;

public class FinancialForecast {
    public double futureValue(double presentValue, double growthRate, int years) {
    	if (years == 0) {
            return presentValue;
        }
        return (1 + growthRate) * futureValue(presentValue, growthRate, years - 1);

    }


}
