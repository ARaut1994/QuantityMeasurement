package com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp;

import com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Entity.Length;
import com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Service.QuantityMeasuerementApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Service.QuantityMeasuerementApplication.demonstrateLengthAddition;

@SpringBootTest
class QuantityMeasuerementApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	public void testFeetEquality_SameValue() {
		QuantityMeasuerementApplication.Feet f1 = new QuantityMeasuerementApplication.Feet(19);
		QuantityMeasuerementApplication.Feet f2 = new QuantityMeasuerementApplication.Feet(19);
		System.out.println("Result for testFeetEquality_SameValue -->"+f1.equals(f2));
	}

	@Test
	public void testFeetEquality_DifferentValue() {
		QuantityMeasuerementApplication.Feet f1 = new QuantityMeasuerementApplication.Feet(19);
		QuantityMeasuerementApplication.Feet f2 = new QuantityMeasuerementApplication.Feet(15);
		System.out.println("Result for testFeeEquality_DifferentValue -->"+f1.equals(f2));
	}

	@Test
	public void testFeetEquality_NullComparison() {
		QuantityMeasuerementApplication.Feet f1 = new QuantityMeasuerementApplication.Feet(19);
		QuantityMeasuerementApplication.Feet f2 = null;
		System.out.println("Result for testFeeEquality_NullComparison -->"+f1.equals(f2));
	}

	@Test
	public void testFeetEquality_DifferentClass() {
		QuantityMeasuerementApplication.Feet f1 = new QuantityMeasuerementApplication.Feet(19);
		Object f2 = new Object();
		System.out.println("Result for testFeetEquality_SameValue -->"+f1.equals(f2));
	}

	@Test
	public void testFeetEquality_SameReference() {
		QuantityMeasuerementApplication.Feet f1 = new QuantityMeasuerementApplication.Feet(19);

		System.out.println("Result for testFeetEquality_SameValue -->"+f1.equals(f1));
	}

	@Test
	public void testInchesEquality_SameValue() {
		QuantityMeasuerementApplication.Inches i1 = new QuantityMeasuerementApplication.Inches(19);
		QuantityMeasuerementApplication.Inches i2 = new QuantityMeasuerementApplication.Inches(19);
		System.out.println("Result for testInchesEquality_SameValue -->"+i1.equals(i2));
	}

	@Test
	public void testInchesEquality_DifferentValue() {
		QuantityMeasuerementApplication.Inches i1 = new QuantityMeasuerementApplication.Inches(19);
		QuantityMeasuerementApplication.Inches i2 = new QuantityMeasuerementApplication.Inches(15);
		System.out.println("Result for testInchesEquality_DifferentValue -->"+i1.equals(i2));
	}

	@Test
	public void testInchesEquality_NullComparison() {
		QuantityMeasuerementApplication.Inches i1 = new QuantityMeasuerementApplication.Inches(19);
		QuantityMeasuerementApplication.Inches i2 = null;
		System.out.println("Result for testInchesEquality_NullComparison -->"+i1.equals(i2));
	}

	@Test
	public void testInchesEquality_DifferentClass() {
		QuantityMeasuerementApplication.Inches i1 = new QuantityMeasuerementApplication.Inches(19);
		Object i2 = new Object();
		System.out.println("Result for testInchesEquality_DifferentClass -->"+i1.equals(i2));
	}

	@Test
	public void testInchesEquality_SameReference() {
		QuantityMeasuerementApplication.Inches i1 = new QuantityMeasuerementApplication.Inches(19);

		System.out.println("Result for testInchesEquality_SameReference -->"+i1.equals(i1));
	}

	@Test
	public void testFeetEquality() {
		Length f1 = new Length(1.0, Length.LengthUnit.FEET);
		Length f2 = new Length(1.0,Length.LengthUnit.FEET);
		System.out.println("Result of testFeetEquality --> "+f1.equals(f2));
	}

	@Test
	public void testInchesEquality(){
		Length i1 = new Length(1.0, Length.LengthUnit.INCHES);
		Length i2 = new Length(1.0,Length.LengthUnit.INCHES);
		System.out.println("Result of testInchesEquality --> "+i1.equals(i2));
	}

	@Test
	public void testFeetInchesComparison() {
		Length i1 = new Length(12.0, Length.LengthUnit.INCHES);
		Length f1 = new Length(1.0, Length.LengthUnit.FEET);
		System.out.println("Result for demonstrateInchesEquality --> "+i1.equals(f1));
	}

	@Test
	public void testFeetInEquality(){
		Length f1 = new Length(11.0, Length.LengthUnit.FEET);
		Length f2 = new Length(1.0,Length.LengthUnit.FEET);
		System.out.println("Result of testFeetEquality --> "+f1.equals(f2));
	}

	@Test
	public void testInchesInEquality(){
		Length i1 = new Length(19.0, Length.LengthUnit.INCHES);
		Length i2 = new Length(15.0,Length.LengthUnit.INCHES);
		System.out.println("Result for testInchesInEquality --> "+i1.equals(i2));
	}

	@Test
	public void testCrossUnitInEquality() {
		Length i1 = new Length(1.0, Length.LengthUnit.FEET);
		Length i2 = new Length(15.0,Length.LengthUnit.INCHES);
		System.out.println("Result for testCrossUnitInEquality --> "+i1.equals(i2));
	}



	@Test
	public void testYardsEquality_SameValue(){
		Length i1 = new Length(1.0, Length.LengthUnit.YARDS);
		Length i2 = new Length(1.0,Length.LengthUnit.YARDS);
		System.out.println("Result for testYardsEquality_SameValue --> "+i1.equals(i2));
	}

	@Test
	public void testYardsInEquality_DifferentClass(){
		Length i1 = new Length(1.0, Length.LengthUnit.YARDS);
		Length i2 = new Length(15.0,Length.LengthUnit.YARDS);
		System.out.println("Result for testYardsInEquality_DifferentClass --> "+i1.equals(i2));
	}

	@Test
	public void testYardsToFeet_EquivalentValue(){
		Length l1 = new Length(1.0, Length.LengthUnit.YARDS);
		Length l2 = new Length(3.0,Length.LengthUnit.FEET);
		System.out.println("Result for testYardsToFeet_EquivalentValue --> "+l1.equals(l2));
	}

	@Test
	public void testFeetToYards_EquivalentValue(){
		Length l1 = new Length(3.0,Length.LengthUnit.FEET);
		Length l2 = new Length(1.0, Length.LengthUnit.YARDS);
		System.out.println("Result for testFeetToYards_EquivalentValue --> "+l1.equals(l2));
	}

	@Test
	public void testYardsToInches_EquivalentValue(){
		Length l2 = new Length(1.0, Length.LengthUnit.YARDS);
		Length l1 = new Length(36.0,Length.LengthUnit.INCHES);
		System.out.println("Result for testYardsToInches_EquivalentValue --> "+l1.equals(l2));
	}

	@Test
	public void testInchesToYards_EquivalentValue(){
		Length l2 = new Length(1.0, Length.LengthUnit.YARDS);
		Length l1 = new Length(36.0,Length.LengthUnit.INCHES);
		System.out.println("Result for testYardsToInches_EquivalentValue --> "+l1.equals(l2));
	}

	@Test
	public void testYardsToFeet_NonEquivalentValue(){
		Length l2 = new Length(1.0, Length.LengthUnit.YARDS);
		Length l1 = new Length(2.0,Length.LengthUnit.FEET);
		System.out.println("Result for testYardsToFeet_NonEquivalentValue --> "+l1.equals(l2));
	}

	@Test
	public void testCentimeterToInches_EquivalentValue(){
		Length l2 = new Length(1.0, Length.LengthUnit.YARDS);
		Length l1 = new Length(36.0,Length.LengthUnit.INCHES);
		System.out.println("Result for testCentimeterToInches_EquivalentValue --> "+l1.equals(l2));
	}

	@Test
	public void testCentimeterToFeet_EquivalentValue(){
		Length l2 = new Length(1.0, Length.LengthUnit.YARDS);
		Length l1 = new Length(36.0,Length.LengthUnit.INCHES);
		System.out.println("Result for testCentimeterToFeet_EquivalentValue --> "+l1.equals(l2));
	}

	@Test
	public void testCentimeterToFeet_EquivalentValue_MultiUnit(){
		System.out.println("Result for testCentimeterToFeet_EquivalentValue_MultiUnit --> "+new Length(36.0, Length.LengthUnit.INCHES).equals(new Length(1.0, Length.LengthUnit.YARDS)));
	}

	@Test
	public void testEquality_YardWithNullValue(){
		System.out.println("Result for testEquality_YardWithNullValue --> "+new Length(1.0, Length.LengthUnit.YARDS).equals(null));
	}

	@Test
	public void testConversion_FeetToInches(){
		Length l1 = new Length(1.0, Length.LengthUnit.FEET);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.INCHES));
	}

	@Test
	public void testConversion_InchesToFeet(){
		Length l1 = new Length(24.0, Length.LengthUnit.INCHES);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.FEET));
	}

	@Test
	public void testConversion_YardsToInches(){
		Length l1 = new Length(1.0, Length.LengthUnit.YARDS);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.INCHES));
	}

	@Test
	public void testConversion_InchesToYard(){
		Length l1 = new Length(72.0, Length.LengthUnit.INCHES);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.YARDS));
	}

	@Test
	public void testConversion_CentimeterToInches(){
		Length l1 = new Length(2.54, Length.LengthUnit.CENTIMETERS);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.INCHES));
	}

	@Test
	public void testConversion_FeetToYard(){
		Length l1 = new Length(6.0, Length.LengthUnit.FEET);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.YARDS));
	}

	@Test
	public void testConversion_ZeroValue(){
		Length l1 = new Length(0.0, Length.LengthUnit.FEET);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.INCHES));
	}

	@Test
	public void testConversion_NegativeValue(){
		Length l1 = new Length(-1.0, Length.LengthUnit.FEET);
		System.out.println(l1+ " --> "+l1.convertTo(Length.LengthUnit.INCHES));
	}

	@Test
	public void testAddition_SameUnit_FeetPlusFeet(){
		System.out.println("testAddition_SameUnit_FeetPlusFeet Result --> "+demonstrateLengthAddition(new Length(1.0d,Length.LengthUnit.FEET),new Length(2.0d,Length.LengthUnit.FEET)));

	}

	@Test
	public void testAddition_SameUnit_InchesPlusInches(){
		System.out.println("testAddition_SameUnit_InchesPlusInches Result --> "+demonstrateLengthAddition(new Length(6.0d,Length.LengthUnit.INCHES),new Length(6.0d,Length.LengthUnit.INCHES)));
	}

	@Test
	public void testAddition_SameUnit_FeetPlusInches(){
		System.out.println("testAddition_SameUnit_FeetPlusInches Result --> "+demonstrateLengthAddition(new Length(6.0d,Length.LengthUnit.INCHES),new Length(6.0d,Length.LengthUnit.INCHES)));
	}

	@Test
	public void testAddition_SameUnit_InchesPlusFeet(){
		System.out.println("testAddition_SameUnit_InchesPlusFeet Result --> "+demonstrateLengthAddition(new Length(12.0d,Length.LengthUnit.INCHES),new Length(6.0d,Length.LengthUnit.FEET)));
	}

	@Test
	public void testAddition_SameUnit_YardsPlusFeet(){
		System.out.println("testAddition_SameUnit_YardsPlusFeet Result --> "+demonstrateLengthAddition(new Length(1.0d,Length.LengthUnit.YARDS	),new Length(6.0d,Length.LengthUnit.FEET)));

	}

	@Test
	public void testAddition_SameUnit_CentimeterPlusInches(){
		System.out.println("testAddition_SameUnit_CentimeterPlusInches Result --> "+demonstrateLengthAddition(new Length(6.0d,Length.LengthUnit.INCHES),new Length(6.0d,Length.LengthUnit.INCHES)));

	}

	@Test
	public void testAddition_AdditionWithZero(){
		System.out.println("testAddition_AdditionWithZero Result --> "+demonstrateLengthAddition(new Length(2.54d,Length.LengthUnit.CENTIMETERS),new Length(1.0d,Length.LengthUnit.INCHES)));

	}

	@Test
	public void testAddition_NegativeValue(){
		System.out.println("testAddition_NegativeValue Result --> "+demonstrateLengthAddition(new Length(6.0d,Length.LengthUnit.INCHES),new Length(-0.002d,Length.LengthUnit.INCHES)));

	}

	@Test
	public void testAddition_NullecondOperand(){
		System.out.println("testAddition_NullecondOperand Result --> "+demonstrateLengthAddition(new Length(6.0d,Length.LengthUnit.INCHES),null));

	}

	@Test
	public void testAddition_LargeValues(){
		System.out.println("testAddition_LargeValues Result --> "+demonstrateLengthAddition(new Length(180000.0d,Length.LengthUnit.INCHES),new Length(6.0d,Length.LengthUnit.INCHES)));

	}

	@Test
	public void testAddition_SmallValues(){
		System.out.println("testAddition_SmallValues Result --> "+demonstrateLengthAddition(new Length(0.0001d,Length.LengthUnit.INCHES),new Length(0.0006d,Length.LengthUnit.INCHES)));

	}

	@Test
	public void testAddition_ExplicitTargateUnit_Feet(){
		Length l1 = new Length(1.0, Length.LengthUnit.FEET);
		Length l2 = new Length(12.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 1 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.FEET));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_Inches(){
		Length l1 = new Length(1.0, Length.LengthUnit.FEET);
		Length l2 = new Length(12.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 2 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.YARDS));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_Yards(){
		Length l1 = new Length(1.0, Length.LengthUnit.FEET);
		Length l2 = new Length(12.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 3 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.YARDS));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_Centimeter(){
		Length l1 = new Length(1.0, Length.LengthUnit.INCHES);
		Length l2 = new Length(1.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 4 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.CENTIMETERS));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_SameAsFirstOP(){
		Length l1 = new Length(2.0, Length.LengthUnit.YARDS);
		Length l2 = new Length(3.0, Length.LengthUnit.FEET	);
		System.out.println("UG7 --> Test 5 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.YARDS));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_SameAsSecondOP(){
		Length l1 = new Length(2.0, Length.LengthUnit.YARDS);
		Length l2 = new Length(3.0, Length.LengthUnit.FEET);
		System.out.println("UG7 --> Test 6 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.FEET));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_Commutativity(){
		Length l1 = new Length(1.0, Length.LengthUnit.FEET);
		Length l2 = new Length(12.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 9 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.YARDS));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_WithZero(){
		Length l1 = new Length(5.0, Length.LengthUnit.FEET);
		Length l2 = new Length(0.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 10 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.YARDS));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_NegativeValues(){
		Length l1 = new Length(5.0, Length.LengthUnit.FEET);
		Length l2 = new Length(0.0, Length.LengthUnit.FEET);
		System.out.println("UG7 --> Test 11 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.INCHES));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_NullTargateUnit(){
		Length l1 = new Length(5.0, Length.LengthUnit.FEET);
		Length l2 = new Length(-2.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 12 --> "+demonstrateLengthAddition(l1,l2, null));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_LargeToSmallscale(){
		Length l1 = new Length(1000.0, Length.LengthUnit.FEET);
		Length l2 = new Length(500.0, Length.LengthUnit.FEET);
		System.out.println("UG7 --> Test 13 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.INCHES));
	}

	@Test
	public void testAddition_ExplicitTargateUnit_SmallToLargescale(){
		Length l1 = new Length(12.0, Length.LengthUnit.INCHES);
		Length l2 = new Length(12.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 13 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.YARDS));
	}

	/*@Test
	public void testAddition_ExplicitTargateUnit_PrecisionTolerance(){
		Length l1 = new Length(5.0, Length.LengthUnit.FEET);
		Length l2 = new Length(0.0, Length.LengthUnit.INCHES);
		System.out.println("UG7 --> Test 14 --> "+demonstrateLengthAddition(l1,l2, Length.LengthUnit.YARDS));
	}
*/



}
