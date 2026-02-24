package com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Service;

import com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Entity.Length;

import java.util.Objects;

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

    public static boolean demonstrateLengthEquality(Length l1, Length l2) {
        return l1.equals(l2);
    }

    public static void demonstrateFeetEquality() {
        Length f1 = new Length(1.0, Length.LengthUnit.FEET);
        Length f2 = new Length(1.0,Length.LengthUnit.FEET);
        System.out.println("Result for demonstrateFeetEquality --> "+f1.equals(f2));
    }

    public static void demonstrateInchesEquality() {
        Length i1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length i2 = new Length(1.0,Length.LengthUnit.INCHES);
        System.out.println("Result for demonstrateInchesEquality --> "+i1.equals(i2));
    }

    public static void demonstrateFeetInchesComparison() {
        Length i1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length f1 = new Length(1.0, Length.LengthUnit.FEET);
        System.out.println("Result for demonstrateInchesEquality --> "+i1.equals(f1));
    }

    public static void demonstrateLengthComparison(Length l1,Length l2) {
        System.out.println("Result for demonstrateLengthComparison --> "+l1.equals(l2));
    }

    public static void add(Length l1, Length l2) {
       Length result = l1.convertFromBaseToTargateUnit(l2);
    }
    public static Length demonstrateLengthAddition(Length l1, Length l2){
        return l1.convertFromBaseToTargateUnit(l2);
    }

        public static Length demonstrateLengthAddition(Length l1, Length l2, Length.LengthUnit targateUnit){
        if(targateUnit == null){
            throw new IllegalArgumentException("Non null targate unit expected");
        }
        Length result = l1.convertFromBaseToTargateUnit(l2);
        double value = result.convertToBaseUnit() ;//+ result.convertToBaseUnit();
        return result.convertFromBaseToTargetUnit(value, Length.LengthUnit.FEET);

    }

   /* public static Length convertFromBaseToTargateUnit(Length l1, Length l2){
        return l1.convertFromBaseToTargateUnit(l2);
    }

    private static Length convertFromBaseToTargetUnit(double baseUnit, Length.LengthUnit targetUnit){
        return new Length(Math.round(baseUnit / targetUnit.getConversionFactor() * 100.0) / 100.0, targetUnit);
    }*/

    public static Length demonstrateLengthConversion(Length length, Length.LengthUnit targateUnit){
        if(targateUnit == null){
            throw new IllegalArgumentException("Non null targate unit expected");
        }

        return length.convertTo(targateUnit);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    public static void main(String[] args) {

        //UG!
        /*Feet length1 = new Feet(19d);
        Feet length2 = new Feet(19d);
        System.out.println("Result --> "+length1.equals(length2));*/



        //UG2
		/*demonstrateFeetEquality();
		demonstrateInchesEquality();*/

        //UG3
        Length l1 = new Length(1.0d, Length.LengthUnit.FEET);
        Length l2 = new Length(12.0d, Length.LengthUnit.INCHES);
        System.out.println("Are length Equal ? "+l1.equals(l2));


        //UG3
        demonstrateLengthEquality(l1,l2);
		demonstrateFeetEquality();
		demonstrateInchesEquality();
        demonstrateFeetInchesComparison();

        //UG5
        demonstrateLengthComparison(new Length(1.0d,Length.LengthUnit.FEET),new Length(12.0d, Length.LengthUnit.INCHES));
        demonstrateLengthComparison(new Length(1.0d,Length.LengthUnit.YARDS),new Length(36.0d, Length.LengthUnit.INCHES));
        demonstrateLengthComparison(new Length(100.0d,Length.LengthUnit.CENTIMETERS),new Length(39.3701d, Length.LengthUnit.INCHES));
        demonstrateLengthComparison(new Length(1.0d,Length.LengthUnit.CENTIMETERS),new Length(0.393701d, Length.LengthUnit.INCHES));


        //UG6
        System.out.println("Result --> "+demonstrateLengthAddition(new Length(1.0d,Length.LengthUnit.FEET),new Length(2.0d,Length.LengthUnit.FEET)));

        //UG7
        System.out.println("UG7 --> ");
        System.out.println(demonstrateLengthAddition(
                new Length(1.0d,Length.LengthUnit.FEET),
                new Length(12.0d, Length.LengthUnit.INCHES),
                Length.LengthUnit.FEET
        ));
    }
}
