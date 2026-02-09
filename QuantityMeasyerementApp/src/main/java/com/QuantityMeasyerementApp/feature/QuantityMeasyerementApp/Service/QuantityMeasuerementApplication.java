package com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Service;

public class QuantityMeasuerementApplication {
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Feet feet = (Feet) o;
            return Double.compare(value, feet.value) == 0;
        }

    }
    public static void main(String[] args) {

		/*SpringApplication.run(QuantityMeasyerementAppApplication.class, args);
		demonstrateFeetEquality();
		demonstrateInchesEquality();*/

        Feet length1 = new Feet(19d);
        Feet length2 = new Feet(19d);
        System.out.println("Result --> "+length1.equals(length2));


    }
}
