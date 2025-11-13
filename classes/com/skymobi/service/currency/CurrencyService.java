package com.skymobi.service.currency;

import java.util.Date;

import com.skymobi.handler.SkymobiHandler;
import com.skymobi.message.currency.CurrencyIDCode;
import com.skymobi.message.currency.CurrencyModifyWithAppInfoResponse;
import com.skymobi.message.currency.CurrencyQueryResponse;

public class CurrencyService {

	public static CurrencyQueryResponse queryCurrencyBalance(SkymobiHandler handler, Object skyId,
			CurrencyIDCode[] currencyIDCodes) {
		// TODO Auto-generated method stub
		return null;
	}

	public static CurrencyModifyWithAppInfoResponse dealCurrencyWithAppInfo(SkymobiHandler handler, long skyId,
			CurrencyIDCode currencyCode, int amount, long reasonId, byte[] userAppDetailInfo, long productId,
			String productName, long productQuantity, Date productExpiryDate, long businessId, String businessName,
			long payType) {
		// TODO Auto-generated method stub
		return null;
	}

	public static CurrencyModifyWithAppInfoResponse dealCurrencyWithAppInfo(SkymobiHandler handler, long skyId,
			CurrencyIDCode currencyCode, long amount, long reasonId, byte[] userAppDetailInfo, long productId,
			String productName, long productQuantity, Date productExpiryDate, long businessId, String businessName,
			long payType) {
		// TODO Auto-generated method stub
		return null;
	}


}
