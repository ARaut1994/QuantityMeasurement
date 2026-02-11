package com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Entity;

public class Length {
    private final double value;
    private final LengthUnit unit;


    public enum LengthUnit {
        FEET(12.0d),     INCHES(1.0d), YARDS(36.0d), CENTIMETERS(0.393701);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor(){
            return conversionFactor;
        }
    }

    public Length (double value,LengthUnit unit) {
        this.unit = unit;
        this.value = value;
    }

    private double convertToBaseUnit(){
        return this.value * unit.getConversionFactor();
    }

    public boolean compare(Length length) {
        if(length == null) return false;
        if(Double.compare(convertToBaseUnit(),length.convertToBaseUnit()) == 0) {
            return true;
        }
        else return false;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if(this == o) return true;
        Length length = (Length) o;
        return this.compare((Length) o);
    }

    public static void main(String[] args) {
        //UG3
        Length l1 = new Length(1.0d, Length.LengthUnit.FEET);
        Length l2 = new Length(12.0d, Length.LengthUnit.INCHES);
        System.out.println("Are length Equal ? "+l1.equals(l2));


        Length l3 = new Length(1.0d, LengthUnit.YARDS);
        Length l4 = new Length(36.0d, Length.LengthUnit.INCHES);
        System.out.println("Are length Equal ? "+l3.equals(l4));


        Length l5 = new Length(100.0d, LengthUnit.CENTIMETERS);
        Length l6 = new Length(39.3701d, Length.LengthUnit.INCHES);
        System.out.println("Are length Equal ? "+l5.equals(l6));
    }

}
