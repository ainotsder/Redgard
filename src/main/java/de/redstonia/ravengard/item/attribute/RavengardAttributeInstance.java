package de.redstonia.ravengard.item.attribute;

import org.apache.commons.lang3.math.NumberUtils;

public record RavengardAttributeInstance(RavengardAttribute type, float value, RavengardAttributeOperation operation) {
	
	public static RavengardAttributeInstance parseFromItemLoreLine(String loreLine) {
		if(loreLine.isBlank())
			return null;
		String relevantInfo = loreLine.split(" ")[0];

		char prefixSymbol = relevantInfo.charAt(0);
		var type = RavengardAttribute.getFromPrefixSymbol(prefixSymbol);
		if(type == null)
			return null;
		
		var operation = RavengardAttributeOperation.FLAT;
		if(relevantInfo.endsWith("%")) {
			relevantInfo = relevantInfo.substring(0, relevantInfo.length()-1);
			operation = RavengardAttributeOperation.PERCENTAGE;
		}
		
		if(relevantInfo.startsWith("+"))
			relevantInfo = relevantInfo.substring(2);
		else
			relevantInfo = relevantInfo.substring(1);
		
		var value = NumberUtils.toFloat(relevantInfo, Float.NaN);
		if(Float.isNaN(value))
			return null; //TODO: maybe add a log message here
		
		return new RavengardAttributeInstance(type, value, operation);
	}
}
