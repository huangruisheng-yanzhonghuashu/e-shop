package com.shop.core.mapper;

import com.shop.core.domain.talent.Talent;

import java.util.List;

/**
 * 达人信息Mapper接口
 *
 * @author shop
 * @date 2024-01-01
 */
public interface TalentMapper {
    /**
     * 查询达人信息
     *
     * @param talentId 达人信息主键
     * @return 达人信息
     */
    public Talent selectTalentByTalentId(Long talentId);

    /**
     * 查询达人信息列表
     *
     * @param talent 达人信息
     * @return 达人信息集合
     */
    public List<Talent> selectTalentList(Talent talent);

    /**
     * 新增达人信息
     *
     * @param talent 达人信息
     * @return 结果
     */
    public int insertTalent(Talent talent);

    /**
     * 修改达人信息
     *
     * @param talent 达人信息
     * @return 结果
     */
    public int updateTalent(Talent talent);

    /**
     * 删除达人信息
     *
     * @param talentId 达人信息主键
     * @return 结果
     */
    public int deleteTalentByTalentId(Long talentId);

    /**
     * 批量删除达人信息
     *
     * @param talentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTalentByTalentIds(Long[] talentIds);

    /**
     * 校验达人账号是否唯一
     *
     * @param platformAccount 平台账号
     * @param platformType 平台类型
     * @return 结果
     */
    public Talent checkTalentUnique(String platformAccount, String platformType);
}
