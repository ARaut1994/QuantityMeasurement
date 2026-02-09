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

    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Inches inches = (Inches) o;
            return Double.compare(value, inches.value) == 0;
        }

    }


    public static void demonstrateFeetEquality() {
        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(1.0);
        System.out.println("Result for demonstrateFeetEquality -->"+f1.equals(f2));
    }

    public static void demonstrateInchesEquality() {
        Inches i1 = new Inches(1.0);
        Inches i2 = new Inches(1.0);
        System.out.println("Result for demonstrateInchesEquality -->"+i1.equals(i2));
    }

    public static void main(String[] args) {



        //UG!
        Feet length1 = new Feet(19d);
        Feet length2 = new Feet(19d);
        System.out.println("Result --> "+length1.equals(length2));


        /*SpringApplication.run(QuantityMeasyerementAppApplication.class, args);*/
        //UG2
		demonstrateFeetEquality();
		demonstrateInchesEquality();

    }
}
