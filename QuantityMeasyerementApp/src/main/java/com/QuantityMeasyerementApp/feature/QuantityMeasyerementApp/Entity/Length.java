package com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Entity;

public class Length {
    private final double value;
    private final LengthUnit unit;


    public enum LengthUnit {
        FEET(12.0d),     INCHES(1.0d);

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
    }

}
