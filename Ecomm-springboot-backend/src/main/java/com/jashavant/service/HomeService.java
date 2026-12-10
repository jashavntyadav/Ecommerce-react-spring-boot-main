package com.jashavant.service;

import com.jashavant.model.Home;
import com.jashavant.model.HomeCategory;

import java.util.List;

public interface HomeService {

    Home creatHomePageData(List<HomeCategory> categories);

}
