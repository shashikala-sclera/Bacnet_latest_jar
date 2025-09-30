package com.serotonin.bacnet4j.discover;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EngineeringUnitConversion {

	public static final Map<String, String> units;

	static {
		Map<String, String> map = new HashMap<String, String>();
		// Acceleration
		map.put("metersPerSecondPerSecond", "m/s²");
		// Area
		map.put("squareMeters", "m²");
		map.put("squareCentimeters", "cm²");
		map.put("squareFeet", "ft²");
		map.put("squareInches", "in²");
		// Currency
		map.put("currency1", "currency 1");
		map.put("currency2", "currency 2");
		map.put("currency3", "currency 3");
		map.put("currency4", "currency 4");
		map.put("currency5", "currency 5");
		map.put("currency6", "currency 6");
		map.put("currency7", "currency 7");
		map.put("currency8", "currency 8");
		map.put("currency9", "currency 9");
		map.put("currency10", "currency 10");
		// Electrical
		map.put("milliamperes", "mA");
		map.put("amperes", "A");
		map.put("amperesPerMeter", "A/m");
		map.put("amperesPerSquareMeter", "A/m²");
		map.put("ampereSquareMeters", "Am²");
		map.put("decibels", "dB");
		map.put("decibelsMillivolt", "dBmV");
		map.put("decibelsVolt", "dBV");
		map.put("farads", "F");
		map.put("henrys", "H");
		map.put("ohms", "Ω");
		map.put("ohmMeterSquaredPerMeter", "Ωm² per m");
		map.put("ohmMeters", "Ωm");
		map.put("milliohms", "mΩ");
		map.put("kilohms", "kΩ");
		map.put("megohms", "MΩ");
		map.put("microsiemens", "µ/Ω");
		map.put("millisiemens", "m/Ω");
		map.put("siemens", "per Ω");
		map.put("siemensPerMeter", "per Ωm");
		map.put("teslas", "T");
		map.put("volts", "V");
		map.put("millivolts", "mV");
		map.put("kilovolts", "kV");
		map.put("megavolts", "MV");
		map.put("voltAmperes", "VA");
		map.put("kilovoltAmperes", "kVA");
		map.put("megavoltAmperes", "MVA");
		map.put("voltAmperesReactive", "VAR");
		map.put("kilovoltAmperesReactive", "kVAR");
		map.put("megavoltAmperesReactive", "MVAR");
		map.put("voltsPerDegreeKelvin", "V/°K");
		map.put("voltsPerMeter", "V/m");
		map.put("degreesPhase", "°");
		map.put("powerFactor", "");
		map.put("webers", "Wb");
		// Energy
		map.put("ampereSeconds", "As");
		map.put("voltAmpereHours", "VAh");
		map.put("kilovoltAmpereHours", "kVAh");
		map.put("megavoltAmpereHours", "MVAh");
		map.put("voltAmpereHoursReactive", "VAhR");
		map.put("kilovoltAmpereHoursReactive", "kVAhR");
		map.put("megavoltAmpereHoursReactive", "MVAhR");
		map.put("voltSquareHours", "V²h");
		map.put("ampereSquareHours", "A²h");
		map.put("joules", "J");
		map.put("kilojoules", "kJ");
		map.put("kilojoulesPerKilogram", "kJ/kg");
		map.put("megajoules", "MJ");
		map.put("wattHours", "Wh");
		map.put("kilowattHours", "kWh");
		map.put("megawattHours", "MWh");
		map.put("wattHoursReactive", "WhR");
		map.put("kilowattHoursReactive", "kWhR");
		map.put("megawattHoursReactive", "MWhR");
		map.put("btus", "Btu");
		map.put("kiloBtus", "kBtu");
		map.put("megaBtus", "MBtu");
		map.put("therms", "thm");
		map.put("tonHours", "ton hours");
		// Enthalpy
		map.put("joulesPerKilogramDryAir", "J/kg dry air");
		map.put("kilojoulesPerKilogramDryAir", "kJ/kg dry air");
		map.put("megajoulesPerKilogramDryAir", "MJ/kg dry air");
		map.put("btusPerPoundDryAir", "Btu/lb dry air");
		map.put("btusPerPound", "Btu/lb");
		// Entropy
		map.put("joulesPerDegreeKelvin", "J/°K");
		map.put("kilojoulesPerDegreeKelvin", "kJ/°K");
		map.put("megajoulesPerDegreeKelvin", "MJ/°K");
		map.put("joulesPerKilogramDegreeKelvin", "J/kg°K");
		// Force
		map.put("newton", "N");
		// Frequency
		map.put("cyclesPerHour", "cycles/h");
		map.put("cyclesPerMinute", "cycles/min");
		map.put("hertz", "Hz");
		map.put("kilohertz", "kHz");
		map.put("megahertz", "MHz");
		map.put("perHour", "per hour");
		// Humidity
		map.put("gramsOfWaterPerKilogramDryAir", "grams of H2O/kg dry air");
		map.put("percentRelativeHumidity", "%RH");
		// Length
		map.put("micrometers", "µm");
		map.put("millimeters", "mm");
		map.put("centimeters", "cm");
		map.put("kilometers", "km");
		map.put("meters", "m");
		map.put("inches", "in");
		map.put("feet", "ft");
		// Light
		map.put("candelas", "cd");
		map.put("candelasPerSquareMeter", "cd/m²");
		map.put("wattsPerSquareFoot", "W/ft²");
		map.put("wattsPerSquareMeter", "W/m²");
		map.put("lumens", "lm");
		map.put("luxes", "lx");
		map.put("footCandles", "fc");
		// Mass
		map.put("milligrams", "mg");
		map.put("grams", "g");
		map.put("kilograms", "kg");
		map.put("poundsMass", "lb");
		map.put("tons", "tons");
		// Mass Flow
		map.put("gramsPerSecond", "g/s");
		map.put("gramsPerMinute", "g/min");
		map.put("kilogramsPerSecond", "kg/s");
		map.put("kilogramsPerMinute", "kg/min");
		map.put("kilogramsPerHour", "kg/h");
		map.put("poundsMassPerSecond", "lb/s");
		map.put("poundsMassPerMinute", "lb/min");
		map.put("poundsMassPerHour", "lb/h");
		map.put("tonsPerHour", "tons/h");
		// Power
		map.put("milliwatts", "mW");
		map.put("watts", "W");
		map.put("kilowatts", "kW");
		map.put("megawatts", "MW");
		map.put("btusPerHour", "Btu/h");
		map.put("kiloBtusPerHour", "kBtu/h");
		map.put("joulesPerHour", "J/h");
		map.put("horsepower", "HP");
		map.put("tonsRefrigeration", "TOR");
		// Pressure
		map.put("pascals", "Pa");
		map.put("hectopascals", "hectopascals");
		map.put("kilopascals", "kPa");
		map.put("millibars", "mBa");
		map.put("bars", "Ba");
		map.put("poundsForcePerSquareInch", "psi");
		map.put("millimetersOfWater", "mm of H2O");
		map.put("centimetersOfWater", "cm of H2O");
		map.put("inchesOfWater", "inches of H2O");
		map.put("millimetersOfMercury", "mm of Hg");
		map.put("centimetersOfMercury", "cm of Hg");
		map.put("inchesOfMercury", "inches of Hg");
		//Temperature
		map.put("degreesCelsius", "°C");
		map.put("degreesKelvin", "°K");
		map.put("degreesKelvinPerHour", "°K/h");
		map.put("degreesKelvinPerMinute", "°K/min");
		map.put("degreesFahrenheit", "°F");
		map.put("degreeDaysCelsius", "°C days");
		map.put("degreeDaysFahrenheit", "°F days");
		map.put("deltaDegreesFahrenheit", "°F delta");
		map.put("deltaDegreesKelvin", "°K delta");
		//Time
		map.put("years", "years");
		map.put("months", "months");
		map.put("weeks", "weeks");
		map.put("days", "days");
		map.put("hours", "h");
		map.put("minutes", "min");
		map.put("seconds", "s");
		map.put("hundredthsSeconds", "cs");
		map.put("milliseconds", "ms");
		// Torque
		map.put("newtonMeters", "Nm");
		// Velocity
		map.put("millimetersPerSecond", "mm/s");
		map.put("millimetersPerMinute", "mm/min");
		map.put("metersPerSecond", "m/s");
		map.put("metersPerMinute", "m/min");
		map.put("metersPerHour", "m/h");
		map.put("kilometersPerHour", "km/h");
		map.put("feetPerSecond", "ft/s");
		map.put("feetPerMinute", "ft/min");
		map.put("milesPerHour", "miles/h");
		// Volume
		map.put("cubicFeet", "ft³");
		map.put("cubicMeters", "m³");
		map.put("imperialGallons", "imp gal");
		map.put("milliliters", "mL");
		map.put("liters", "L");
		map.put("usGallons", "U.S. gal");
		// Volumetric Flow
		map.put("cubicFeetPerSecond", "ft³/s");
		map.put("cubicFeetPerMinute", "ft³/min");
		map.put("millionStandardCubicFeetPerMinute", "million std. ft³/min");
		map.put("cubicFeetPerHour", "ft³/h");
		map.put("cubicFeetPerDay", "ft³/day");
		map.put("standardCubicFeetPerDay", "std. ft³/day");
		map.put("millionStandardCubicFeetPerDay", "million std. ft³/day");
		map.put("thousandCubicFeetPerDay", "thousand ft³/day");
		map.put("thousandStandardCubicFeetPerDay", "thousand std. ft³/day");
		map.put("poundsMassPerDay", "lb/day");
		map.put("cubicMetersPerSecond", "m³/s");
		map.put("cubicMetersPerMinute", "m³/min");
		map.put("cubicMetersPerHour", "m³/h");
		map.put("cubicMetersPerDay", "m³/day");
		map.put("imperialGallonsPerMinute", "imp gal/min");
		map.put("millilitersPerSecond", "mL/s");
		map.put("litersPerSecond", "L/s");
		map.put("litersPerMinute", "L/min");
		map.put("litersPerHour", "L/h");
		map.put("usGallonsPerMinute", "U.S. gal/min");
		map.put("usGallonsPerHour", "U.S. gal/h");
		// Other
		map.put("degreesAngular", "rad");
		map.put("degreesCelsiusPerHour", "°C/h");
		map.put("degreesCelsiusPerMinute", "°C/min");
		map.put("degreesFahrenheitPerHour", "°F/h");
		map.put("degreesFahrenheitPerMinute", "°F/min");
		map.put("jouleSeconds", "Js");
		map.put("kilogramsPerCubicMeter", "kg/m³");
		map.put("kilowattHoursPerSquareMeter", "kWh/m²");
		map.put("kilowattHoursPerSquareFoot", "kWh/ft²");
		map.put("wattHoursPerCubicMeter", "Wh/m³");
		map.put("joulesPerCubicMeter", "J/m³");
		map.put("megajoulesPerSquareMeter", "MJ/m²");
		map.put("megajoulesPerSquareFoot", "MJ/ft²");
		map.put("molePercent", "%");
		map.put("noUnits", "");
		map.put("newtonSeconds", "Ns");
		map.put("newtonsPerMeter", "N/m");
		map.put("partsPerMillion", "ppm");
		map.put("partsPerBillion", "ppb");
		map.put("pascalSeconds", "Pas");
		map.put("percent", "%");
		map.put("percentObscurationPerFoot", "percent obs/ft");
		map.put("percentObscurationPerMeter", "percent obs/m");
		map.put("percentPerSecond", "percent/s");
		map.put("perMinute", "per minute");
		map.put("perSecond", "per second");
		map.put("psiPerDegreeFahrenheit", "psi/°F");
		map.put("radians", "rad");
		map.put("radiansPerSecond", "rad/s");
		map.put("revolutionsPerMinute", "rpm");
		map.put("squareMetersPerNewton", "m²/N");
		map.put("wattsPerMeterPerDegreeKelvin", "W/m°K");
		map.put("wattsPerSquareMeterDegreeKelvin", "W/m²°K");
		map.put("perMille", "per mile");
		map.put("gramsPerGram", "g per g");
		map.put("kilogramsPerKilogram", "kg per kg");
		map.put("gramsPerKilogram", "g per kg");
		map.put("milligramsPerGram", "mg per g");
		map.put("milligramsPerKilogram", "mg per kg");
		map.put("gramsPerMilliliter", "g/mL");
		map.put("gramsPerLiter", "g/L");
		map.put("milligramsPerLiter", "mg/L");
		map.put("microgramsPerLiter", "µg/L");
		map.put("gramsPerCubicMeter", "g/m³");
		map.put("milligramsPerCubicMeter", "mg/m³");
		map.put("microgramsPerCubicMeter", "µg/m³");
		map.put("nanogramsPerCubicMeter", "ng/m³");
		map.put("gramsPerCubicCentimeter", "g/cm³");
		map.put("becquerels", "Bq");
		map.put("kilobecquerels", "kBq");
		map.put("megabecquerels", "MBq");
		map.put("gray", "Gy");
		map.put("milligray", "mGy");
		map.put("microgray", "µGy");
		map.put("sieverts", "Sv");
		map.put("millisieverts", "mSv");
		map.put("microsieverts", "µSv");
		map.put("microsievertsPerHour", "µSv/h");
		map.put("millirems", "milli rem");
		map.put("milliremsPerHour", "milli rem/h");
		map.put("decibelsA", "dB");
		map.put("nephelometricTurbidityUnit", "NTU");
		map.put("pH", "pH");
		map.put("gramsPerSquareMeter", "g/m²");
		map.put("minutesPerDegreeKelvin", "min/°K");
		units = Collections.unmodifiableMap(map);
	}
}
