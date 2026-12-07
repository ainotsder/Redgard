package de.redstonia.ravengard.item.attribute;

import org.apache.commons.lang3.math.NumberUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record RavengardAttributeInstance(RavengardAttribute type, float value, RavengardAttributeOperation operation) {
	private static final Pattern ATTRIBUTE_PATTERN = Pattern.compile("(^[^.\\d\\s])([+-]?[\\d.]+)(%?)");

	public static RavengardAttributeInstance parseFromItemLoreLine(String loreLine) {
		Matcher matcher = ATTRIBUTE_PATTERN.matcher(loreLine);
		if (!matcher.find())
			return null;

		char prefixSymbol = matcher.group(1).charAt(0);
		RavengardAttribute type = RavengardAttribute.getFromPrefixSymbol(prefixSymbol);
		if (type == null)
			return null;

		float value = NumberUtils.toFloat(matcher.group(2));
		if (Float.isNaN(value))
			return null;

		var operation = matcher.group(3).isBlank() ? RavengardAttributeOperation.FLAT : RavengardAttributeOperation.PERCENTAGE;
		return new RavengardAttributeInstance(type, value, operation);
	}
}
