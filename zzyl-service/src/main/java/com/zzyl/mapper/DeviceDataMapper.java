package com.zzyl.mapper;

import com.zzyl.entity.DeviceData;
import com.zzyl.vo.DeviceDataGraphVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface DeviceDataMapper {
    int deleteByPrimaryKey(Long id);

    int insert(DeviceData record);

    int insertSelective(DeviceData record);

    DeviceData selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(DeviceData record);

    int updateByPrimaryKey(DeviceData record);

    /**
     * 这是Mybatis Generator拓展插件生成的方法(请勿删除).
     * This method corresponds to the database table device_data
     *
     * @mbg.generated
     * @author hewei
     */
    int batchInsert(@Param("list") List<DeviceData> list);

    List<DeviceDataGraphVo> queryDeviceDataListByDay(String iotId,
                                                     String functionId,
                                                     LocalDateTime minCreateTime,
                                                     LocalDateTime maxCreateTime);
}