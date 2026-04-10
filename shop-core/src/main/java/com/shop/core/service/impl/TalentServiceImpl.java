package com.shop.core.service.impl;

import com.shop.common.exception.ServiceException;
import com.shop.common.utils.StringUtils;
import com.shop.core.domain.talent.Talent;
import com.shop.core.mapper.TalentMapper;
import com.shop.core.service.ITalentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 达人信息Service业务层处理
 *
 * @author shop
 * @date 2024-01-01
 */
@Service
public class TalentServiceImpl implements ITalentService {

    @Autowired
    private TalentMapper talentMapper;

    /**
     * 查询达人信息
     *
     * @param talentId 达人信息主键
     * @return 达人信息
     */
    @Override
    public Talent selectTalentByTalentId(Long talentId) {
        return talentMapper.selectTalentByTalentId(talentId);
    }

    /**
     * 查询达人信息列表
     *
     * @param talent 达人信息
     * @return 达人信息
     */
    @Override
    public List<Talent> selectTalentList(Talent talent) {
        return talentMapper.selectTalentList(talent);
    }

    /**
     * 新增达人信息
     *
     * @param talent 达人信息
     * @return 结果
     */
    @Override
    public int insertTalent(Talent talent) {
        return talentMapper.insertTalent(talent);
    }

    /**
     * 修改达人信息
     *
     * @param talent 达人信息
     * @return 结果
     */
    @Override
    public int updateTalent(Talent talent) {
        return talentMapper.updateTalent(talent);
    }

    /**
     * 批量删除达人信息
     *
     * @param talentIds 需要删除的达人信息主键
     * @return 结果
     */
    @Override
    public int deleteTalentByTalentIds(Long[] talentIds) {
        return talentMapper.deleteTalentByTalentIds(talentIds);
    }

    /**
     * 删除达人信息信息
     *
     * @param talentId 达人信息主键
     * @return 结果
     */
    @Override
    public int deleteTalentByTalentId(Long talentId) {
        return talentMapper.deleteTalentByTalentId(talentId);
    }

    /**
     * 校验达人账号是否唯一
     *
     * @param talent 达人信息
     * @return 结果
     */
    @Override
    public String checkTalentUnique(Talent talent) {
        Long talentId = StringUtils.isNull(talent.getTalentId()) ? -1L : talent.getTalentId();
        Talent info = talentMapper.checkTalentUnique(talent.getPlatformAccount(), talent.getPlatformType());
        if (StringUtils.isNotNull(info) && info.getTalentId().longValue() != talentId.longValue()) {
            return "达人账号已存在";
        }
        return "0";
    }
}
