package DataOnly;

import java.io.Serializable;
import java.text.DecimalFormat;

import DataObjects.DataQplace;
import Enumerations.QplacePrintSetting;

public class Qplace implements Cloneable, Serializable {
	private static final long serialVersionUID = 1L;

	// Overriding clone() method of Object class
	public Qplace clone() throws CloneNotSupportedException {
		return (Qplace) super.clone();
	}

	public Psivector Psi;
	public Vvector V;
	public Float UnfuzzifiedValue;
	public QplacePrintSetting PrintingSetting;

	public Qplace(Psivector Psi, QplacePrintSetting PrintingSetting) {
		this.Psi = Psi;
		this.PrintingSetting = PrintingSetting.PsiOnly;
	}

	public Qplace(Vvector V, QplacePrintSetting PrintingSetting) {
		this.V = V;
		this.Psi = this.V.GetPsi();
		this.PrintingSetting = PrintingSetting;
	}

	public Qplace(Psivector Psi, Vvector V, QplacePrintSetting PrintingSetting) {
		this.V = V;
		this.Psi = Psi;
		this.PrintingSetting = PrintingSetting;
	}

	public boolean isUnfuzzify = false;

	public Qplace(Float f) {
		this.UnfuzzifiedValue = f;
		FuzzyVector v = new FuzzyVector(f);
		DataQplace q = new DataQplace();
		q.SetValue(v.GenerateQPlaceToken(v.Values));
		this.Psi = q.Value.Psi;
		isUnfuzzify = true;
		this.PrintingSetting = QplacePrintSetting.PsiOnly;

	}

	public Qplace() {
	}

	public String toString() {

		switch (PrintingSetting) {
		case Both:
			// return "V:" + V.toString(true);
			return "V:" + V.toString(true) + ", Psi:" + Psi.toString(true);
		case PsiOnly:
			if (isUnfuzzify) {
				Unfuzzify();
				DecimalFormat format = new DecimalFormat("#.00");
				return "Psi:" + format.format(UnfuzzifiedValue) + " " + Psi.toString(true);
			} else
				return "Psi:" + Psi.toString(true);

		case VOnly:
			return "V:" + V.toString(true);
		}
		return "";
	}

	public void Unfuzzify() {
		this.UnfuzzifiedValue = ((this.Psi.ComplexArray.get(0).Real * 1) + (this.Psi.ComplexArray.get(1).Real * 2)
				+ (this.Psi.ComplexArray.get(2).Real * 3) + (this.Psi.ComplexArray.get(3).Real * 4));
	}
}
