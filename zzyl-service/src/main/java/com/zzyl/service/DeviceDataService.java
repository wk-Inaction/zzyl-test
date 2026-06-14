package com.zzyl.service;

import com.zzyl.vo.DeviceDataGraphVo;

import java.util.List;

public interface DeviceDataService {
    List<DeviceDataGraphVo> queryDeviceDataListByDay(String iotId, String functionId, Long startTime, Long endTime);
}
