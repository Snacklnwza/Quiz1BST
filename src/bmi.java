    public class bmi {
    private static final String[] bmiCategory = {"Obese", "Overweight", "Normal weight", "Underweight"};

    public double calculateBMI(double weightKg, double heightCm) {
        if(weightKg <= 20.0 || weightKg > 300.0 || heightCm < 100.0 || heightCm > 250.0) {
            throw new IllegalArgumentException("Invalid input values.");
        }
        double bmi = weightKg / ((heightCm / 100.0) * (heightCm / 100.0));
        return bmi;
    }

    public String classifyBMI(double bmi) {
        if(bmi < 18.5) {
            return bmiCategory[3];
        }
        if(bmi < 23.0) {
            return bmiCategory[2];
        }
        if(bmi < 25.0) {
            return bmiCategory[1];
        }
        return bmiCategory[0];
    }
}
