package com.sb.service;

import java.util.List;
import java.util.Optional;

import com.sb.entity.HR;

public interface HRService {

    HR saveHR(HR hr);

    List<HR> getAllHR();

    Optional<HR> getHRById(int id);

    Optional<HR> searchHR(String name);

    HR updateHR(HR hr);

    void deleteHR(int id);

    HR changeStatus(int id);
}