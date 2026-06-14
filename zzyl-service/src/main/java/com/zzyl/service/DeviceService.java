package com.zzyl.service;

import com.aliyun.iot20180120.models.*;
import com.zzyl.base.PageResponse;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.DeviceDto;
import com.zzyl.dto.DevicePageQueryDto;
import com.zzyl.vo.DeviceVo;
import com.zzyl.vo.ProductVo;

import java.util.List;

/**
 * @author sjqn
 */
public interface DeviceService {

    /**
     * 从物联网平台同步产品列表
     */
    void syncProductList();

    /**
     * 查询所有产品列表
     *
     * @return 产品列表
     */
    List<ProductVo> allProduct();

    /**
     * 按照产品key查询设备列表
     *
     * @param devicePageQueryDto 分页查询请求模型
     * @return 设备列表
     */
    PageResponse<DeviceVo> pageQueryDevice(DevicePageQueryDto devicePageQueryDto);

    /**
     * 查询设备详细数据
     *
     * @param request 查询设备详情请求模型
     * @return 设备详细数据
     */
    DeviceVo queryDeviceDetail(QueryDeviceDetailRequest request);

    /**
     * 查看指定产品的已发布物模型中的功能定义详情
     *
     * @param request 查询已发布物模型请求模型
     * @return 已发布物模型中的功能定义详情
     */
    ResponseResult<QueryThingModelPublishedResponseBody.QueryThingModelPublishedResponseBodyData> queryThingModelPublished(QueryThingModelPublishedRequest request);


    /**
     * 查询指定设备的物模型运行状态
     *
     * @param request 查询设备的物模型运行状态请求模型
     * @return 物模型运行状态
     */
    ResponseResult<QueryDevicePropertyStatusResponseBody.QueryDevicePropertyStatusResponseBodyData> queryDevicePropertyStatus(QueryDevicePropertyStatusRequest request);

    /**
     * 更新设备
     *
     * @param deviceDto 更新设备请求模型
     */
    void updateDevice(DeviceDto deviceDto);

    /**
     * 删除设备
     *
     * @param request 删除设备请求模型
     */
    void deleteDevice(DeleteDeviceRequest request);

    void registerDevice(DeviceDto deviceDto);
}