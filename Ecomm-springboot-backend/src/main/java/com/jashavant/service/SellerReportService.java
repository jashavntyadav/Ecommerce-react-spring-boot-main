package com.jashavant.service;

import com.jashavant.model.Seller;
import com.jashavant.model.SellerReport;

public interface SellerReportService {
    SellerReport getSellerReport(Seller seller);
    SellerReport updateSellerReport( SellerReport sellerReport);

}
