package com.qh.pay.api.utils;

import com.qh.common.config.CfgKeyConst;
import com.qh.redis.RedisConstants;
import com.qh.redis.service.RedisUtil;
import com.qh.system.domain.ConfigDO;

/**
 * @ClassName QhPayUtil
 * @Description 支付工具类
 * @Date 2017年10月31日 上午11:44:01
 * @version 1.0.0
 */
public class QhPayUtil {
	/**
	 * qh密钥
	 */
	private static final String qhpayKey = "NsXpt407QKN2zq/5x4gK/Q==";

	/**
	 * 商户号前缀
	 */
	private static String merchNoPrefix = ""; 
	/**
	 * 代理商户号前缀
	 */
	private static String agentNoPrefix = ""; 
	
	/***
	 * qh 公钥
	 */
	private static String qhPublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC7rFnizRL9VPLMXeWqHG+UenhNQpdahx0W7gyU1u01mJ2+QOsTzcMa6CR2crIZyLhDjz6g1aFE/lL8J/Rh7OKU7IbWxpPRaUuifi++eRtgIByCfDN5IcLpburaUYUB5AYhofC91SK3WX4kcZlfdQDnSI/6FAokE+9HCaQuOChN+QIDAQAB";
	
	/**
	 * qh私钥
	 */
	private static String qhPrivateKey = "MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBALusWeLNEv1U8sxd5aocb5R6eE1Cl1qHHRbuDJTW7TWYnb5A6xPNwxroJHZyshnIuEOPPqDVoUT+Uvwn9GHs4pTshtbGk9FpS6J+L755G2AgHIJ8M3khwulu6tpRhQHkBiGh8L3VIrdZfiRxmV91AOdIj/oUCiQT70cJpC44KE35AgMBAAECgYAxu4eKUZvhpBw/SfatcKGk8BtnJelj5QAxbl3JJ3dux4WtwBhLhDBatf/Ln7NQn98skA4hotr8pISrK49YT+Tu68HZHhgJIsZV+leB6Y1KcTCJSORui9IMT9O/A0cx9xlOB50dptYVoto6k4PP2L61JMr3D+Jqv3XN5buzc60x7QJBAOUsjiO7xvcEB6JgnqPDso0euFnHpe1SYY1zx7R5IWZDagbI/iAshfF83SDLq+CSZvPp6/aDZPW2TOsgW64Rx38CQQDRpC4iJDeC3uQu4UQrBs+pgCYBnOAR1aoBzh5JpBl5XSrVpNGlmxqWuE5o3oPiwUlAnVSyD3EJ9fnJd7PydOaHAkAR5LmwZo/xZ3olHoAkbzo4tIZWVDVLY1xEjB6yo6aM8oSLxRO6dV977HDjh6OC5EtvjfsjgzzVxocY8KzX2YGHAkAzCYhdsXl+N+tPanIhE3hs6JDYJav7S4wnAlonTXcSL9dkycpsSdVwShB0wW9UPgAqZeMfslivtx2Hqce6SDFzAkBccWJbuWzMJiURKdpXEtZmci/zNk4ZrE3FrGaJSA28M8W+xEkQqjWGR3bZGCuzdE0ZrJExEJm6+j9kqYwZH0yj";
	
	/**
	 * 
	 * @Description 获取商户号前缀
	 * @return
	 */
	public static String getMerchNoPrefix(){
		if("".equals(QhPayUtil.merchNoPrefix)) {
			ConfigDO config = (ConfigDO)RedisUtil.getRedisTemplate().opsForHash().get(RedisConstants.cache_config, CfgKeyConst.merchNoPrefix);
			if(config!=null) {
				QhPayUtil.setMerchNoPrefix(config.getConfigValue());
			}
		}
		return QhPayUtil.merchNoPrefix;
	}

	public static void setMerchNoPrefix(String merchNoPrefix){
		QhPayUtil.merchNoPrefix = merchNoPrefix;
	}
	
	/**
	 * 
	 * @Description 获取代理前缀
	 * @return
	 */
	public static String getAgentNoPrefix(){
		if("".equals(QhPayUtil.agentNoPrefix)) {
			ConfigDO config = (ConfigDO)RedisUtil.getRedisTemplate().opsForHash().get(RedisConstants.cache_config, CfgKeyConst.agentNoPrefix);
			if(config!=null) {
				QhPayUtil.setAgentNoPrefix(config.getConfigValue());
			}
		}
		return QhPayUtil.agentNoPrefix;
	}

	public static void setAgentNoPrefix(String agentNoPrefix){
		QhPayUtil.agentNoPrefix = agentNoPrefix;
	}
	
	/**
	 * 
	 * @Description 加密
	 * @param content
	 * @return
	 */
	public static String encrypt(String content){
		return AesUtil.encrypt(content, qhpayKey);
	}
	
	/**
	 * 
	 * @Description 解密
	 * @param result
	 * @return
	 */
	public static String decrypt(String result){
		return AesUtil.decrypt(result, qhpayKey);
	};
	
	/**
	 * 
	 * @Description 获取聚富公钥
	 * @return
	 */
	public static String getQhPublicKey(){
		if("".equals(QhPayUtil.qhPublicKey)) {
			ConfigDO config = (ConfigDO)RedisUtil.getRedisTemplate().opsForHash().get(RedisConstants.cache_config, CfgKeyConst.platformPublicKey);
			if(config!=null) {
				QhPayUtil.setQhPublicKey(config.getConfigValue());
			}
		}
		return QhPayUtil.qhPublicKey;
	}

	public static void setQhPublicKey(String publicKey){
		QhPayUtil.qhPublicKey = publicKey;
	}
	/**
	 * 
	 * @Description 获取聚富私钥
	 * @return
	 */
	public static String getQhPrivateKey(){
		
		if("".equals(QhPayUtil.qhPrivateKey)) {
			ConfigDO config = (ConfigDO)RedisUtil.getRedisTemplate().opsForHash().get(RedisConstants.cache_config, CfgKeyConst.platformPrivateKey);
			if(config!=null) {
				QhPayUtil.setQhPrivateKey(config.getConfigValue());
			}
		}
		return QhPayUtil.qhPrivateKey;
	}

	public static void setQhPrivateKey(String privateKey){
		QhPayUtil.qhPrivateKey = privateKey;
	}

}
