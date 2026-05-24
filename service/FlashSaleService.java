package org.example.ex1_session9.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {
    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String UserId, String productId) {
        logger.info("Applying discount for user: {} on product: {}", UserId, productId);


        try{
            // Logic
            logger.info("Áp dụng mã Giảm Giá thành công cho user: {} trên sản phẩm: {}", UserId, productId);
        }  catch(Exception e)

    {
        logger.error("Error applying discount for user: {} on product: {}", UserId, productId, e);
    }

    }
}
