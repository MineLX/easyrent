package cn.iocoder.yudao.module.rent.dal.mysql.house;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHousePageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.house.RentHouseDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RentHouseMapper extends BaseMapperX<RentHouseDO> {

    default PageResult<RentHouseDO> selectPageByLandlord(Long landlordId, RentHousePageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentHouseDO>()
                .eq(RentHouseDO::getLandlordId, landlordId)
                .likeIfPresent(RentHouseDO::getHouseName, pageReqVO.getHouseName())
                .eqIfPresent(RentHouseDO::getCity, pageReqVO.getCity())
                .eqIfPresent(RentHouseDO::getDistrict, pageReqVO.getDistrict())
                .eqIfPresent(RentHouseDO::getStatus, pageReqVO.getStatus())
                .betweenIfPresent(RentHouseDO::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(RentHouseDO::getId));
    }

    default PageResult<RentHouseDO> selectPageForTenant(RentHousePageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentHouseDO>()
                .eq(RentHouseDO::getStatus, 1)
                .likeIfPresent(RentHouseDO::getHouseName, pageReqVO.getHouseName())
                .eqIfPresent(RentHouseDO::getCity, pageReqVO.getCity())
                .eqIfPresent(RentHouseDO::getDistrict, pageReqVO.getDistrict())
                .betweenIfPresent(RentHouseDO::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(RentHouseDO::getId));
    }

}
