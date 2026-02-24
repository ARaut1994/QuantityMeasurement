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

        if (unit == null){
            throw new IllegalArgumentException("For Targat Unit not null value expected");
        }

        if(Double.isNaN(value) || Double.isInfinite(value)){
            throw new IllegalArgumentException("Float Value expected");
        }

        this.unit = unit;
        this.value = value;
    }

    public double convertToBaseUnit(){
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
    public String toString() {
        return "Length { " +
                "value=" + value +
                ", unit=" + unit +
                '}';
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if(this == o) return true;
        Length length = (Length) o;
        return this.compare((Length) o);
    }



    public Length convertTo(LengthUnit targatUnit) {
        if(targatUnit == null) {
            throw new IllegalArgumentException("Targate unit is required");
        }
        Length l1 = new Length(this.value, this.unit);

        double baseUnit = l1.convertToBaseUnit();
        return new Length(Math.round(baseUnit / targatUnit.getConversionFactor() * 100.0) / 100.0, targatUnit);

    }

    public Length convertFromBaseToTargateUnit(Length targat) {
        if(targat == null) {
            throw new IllegalArgumentException("Targate unit is required");
        }

        double baseInch  = this.convertToBaseUnit() + targat.convertToBaseUnit();
        Length l1 = new Length(baseInch, LengthUnit.INCHES);
        return l1.convertTo(this.unit);
    }

    public Length convertFromBaseToTargateUnit(Length targat, LengthUnit targetUnit) {
        if(targat == null) {
            throw new IllegalArgumentException("Targate unit is required");
        }

        double baseInch  = this.convertToBaseUnit() + targat.convertToBaseUnit();
        Length l1 = new Length(baseInch, LengthUnit.INCHES);
        return l1.convertTo(targetUnit);
    }

    private Length addAndConvert(Length length, LengthUnit targetUnit){
        if(targetUnit == null){
            throw new IllegalArgumentException("Target unit should not be null");
        }

        double baseUnit  = this.convertToBaseUnit() + length.convertToBaseUnit();
        return  convertFromBaseToTargetUnit(baseUnit, targetUnit);
    }

    public Length convertFromBaseToTargetUnit(double baseUnit, LengthUnit targetUnit){
        return new Length(Math.round(baseUnit / targetUnit.getConversionFactor() * 100.0) / 100.0, targetUnit);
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

        Length l7 = new Length(1.0, LengthUnit.FEET);
        System.out.println(l7 + " --> "+l7.convertTo(LengthUnit.INCHES));

        Length l8 = new Length(3.0,LengthUnit.YARDS);
        System.out.println(l8 + " --> "+l8.convertTo(LengthUnit.FEET));

        Length l9 = new Length(36.0,LengthUnit.INCHES);
        System.out.println(l9+ " --> "+l9.convertTo(LengthUnit.YARDS));

        Length l10 = new Length(1.0,LengthUnit.CENTIMETERS);
        System.out.println(l10+ " --> "+l10.convertTo(LengthUnit.INCHES));

        Length l11 = new Length(0.0,LengthUnit.FEET);
        System.out.println(l11+ " --> "+l11.convertTo(LengthUnit.INCHES));


    }

}
