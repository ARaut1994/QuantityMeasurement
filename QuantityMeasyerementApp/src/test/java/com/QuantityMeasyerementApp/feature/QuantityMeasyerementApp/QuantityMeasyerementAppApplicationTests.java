package com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp;

import com.QuantityMeasyerementApp.feature.QuantityMeasyerementApp.Service.QuantityMeasuerementApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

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

}
