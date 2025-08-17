package com.stripe.system.constance;

public class ConstanceData {
	
	private ConstanceData() {}

	public static final String LINE_ITEMS_QUANITY="line_items[%d][quantity]";
	public static final String LINE_ITEMS_CURRENCY="line_items[%d][price_data][currency]";
	public static final String LINE_ITEMS_PRODUCT_NAME="line_items[%d][price_data][product_data][name]";
	public static final String LINE_ITEMS_UNIT_AMOUNT="line_items[%d][price_data][unit_amount]";
	
	public static final String CANCEL_URL = "cancel_url";
	public static final String SUCCESS_URL = "success_url";
	public static final String MODE_PAYMENT = "payment";
	public static final String MODE = "mode";
	
	
}
