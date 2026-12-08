package DataOnly;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.stream.Collectors;

import DataObjects.DataQplace;
import Enumerations.FZ;
import Enumerations.QplacePrintSetting;

public class FuzzyVector implements Serializable {
	public ArrayList<FuzzyVectorValue> Values = new ArrayList<FuzzyVectorValue>();

	public FuzzyVector(Float A1, Float A2, Float A3, Float A4) {
		Values.add(new FuzzyVectorValue(FZ.A1, A1));
		Values.add(new FuzzyVectorValue(FZ.A2, A2));
		Values.add(new FuzzyVectorValue(FZ.A3, A3));
		Values.add(new FuzzyVectorValue(FZ.A4, A4));
	
	}
	
	public FuzzyVector (Float f) {
		SetScale(f);
		GenerateFuzzyToken(f);
	}

	public ArrayList<FuzzyVectorValue> GetNoneZeroValues() {
		ArrayList<FuzzyVectorValue> result = new ArrayList<FuzzyVectorValue>();
		for (FuzzyVectorValue fuzzyVectorValue : Values) {
			if (fuzzyVectorValue.Value > 0f) {
				result.add(fuzzyVectorValue);
			}
		}
		return result;
	}

	public String toString() {
		if (Values.size() > 1) {
			ArrayList<String> test = (ArrayList<String>) Values.stream().map(x -> x.Value.toString())
					.collect(Collectors.toList());
			return "< " + String.join(" , ", test) + " >";
		}
		return "< No Items Yet >";
	}

	Float SetScale(Float f) {
		BigDecimal bd = new BigDecimal(f).setScale(2, RoundingMode.HALF_UP);
		return bd.floatValue();
	}

	public void GenerateFuzzyToken(Float v) {
		Values = new ArrayList<FuzzyVectorValue>();
		Values.add(new FuzzyVectorValue(FZ.A1, 0f));
		Values.add(new FuzzyVectorValue(FZ.A2, 0f));
		Values.add(new FuzzyVectorValue(FZ.A3, 0f));
		Values.add(new FuzzyVectorValue(FZ.A4, 0f));

		
		if (v == 1.0F) {
			FuzzyVectorValue val = Values.stream().filter((x) -> x.Zone == FZ.A1).findFirst().orElse(null);

			val.Value = 1f;
			return;
		}

		if (v == 2.0F) {
			FuzzyVectorValue val = Values.stream().filter((x) -> x.Zone == FZ.A2).findFirst().orElse(null);

			val.Value = 1f;
			return;
		}

		if (v == 3.0F) {
			FuzzyVectorValue val = Values.stream().filter((x) -> x.Zone == FZ.A3).findFirst().orElse(null);

			val.Value = 1f;
			return;
		}

		if (v == 4.0F) {
			FuzzyVectorValue val = Values.stream().filter((x) -> x.Zone == FZ.A4).findFirst().orElse(null);

			val.Value = 1f;
			return;
		}
		
		if (v <= 0.0F ) {
			FuzzyVectorValue a1 = Values.stream().filter((x) -> x.Zone == FZ.A1).findFirst().orElse(null);

			a1.Value = 0.0F;
			return;
		}
	

		if (v >= 0.0F && v < 2.0F) {
			FuzzyVectorValue a1 = Values.stream().filter((x) -> x.Zone == FZ.A1).findFirst().orElse(null);

			FuzzyVectorValue a2 = Values.stream().filter((x) -> x.Zone == FZ.A2).findFirst().orElse(null);

			a1.Value = 2.0f - v;
			a2.Value = v - 1.0F;

			a1.Value = SetScale(a1.Value);
			a2.Value = SetScale(a2.Value);
			return;
		}

		if (v > 2.0F && v < 3.0F) {
			FuzzyVectorValue a2 = Values.stream().filter((x) -> x.Zone == FZ.A2).findFirst().orElse(null);

			FuzzyVectorValue a3 = Values.stream().filter((x) -> x.Zone == FZ.A3).findFirst().orElse(null);

			a2.Value = 3.0F - v;
			a3.Value = v - 2.0F;

			a2.Value = SetScale(a2.Value);
			a3.Value = SetScale(a3.Value);
			return;
		}

		if (v > 3.0F && v < 4.0F) {
			FuzzyVectorValue a3 = Values.stream().filter((x) -> x.Zone == FZ.A3).findFirst().orElse(null);

			FuzzyVectorValue a4 = Values.stream().filter((x) -> x.Zone == FZ.A4).findFirst().orElse(null);

			a3.Value = 4.0F - v;
			a4.Value = v - 3.0F;

			a3.Value = SetScale(a3.Value);
			a4.Value = SetScale(a4.Value);
			return;
		}

		if (v > 4.0F) {
			FuzzyVectorValue a4 = Values.stream().filter((x) -> x.Zone == FZ.A4).findFirst().orElse(null);

			a4.Value = v;

			a4.Value = SetScale(a4.Value);
			return;
		}
	
		
	
	}
	
	public Qplace GenerateQPlaceToken(ArrayList<FuzzyVectorValue> Values) {
		Qplace result = new Qplace();
		result.Psi = new Psivector(4, new ComplexValue(Values.get(0).Value, 0.0f), new ComplexValue(Values.get(1).Value, 0.0f), 
				new ComplexValue(Values.get(2).Value, 0.0f), new ComplexValue(Values.get(3).Value, 0.0f));
				result.PrintingSetting= QplacePrintSetting.PsiOnly; 
		return result;
	}
}
