package com.ai.yuaicodemother.core.saver;

import cn.hutool.core.util.StrUtil;
import com.ai.yuaicodemother.ai.model.HtmlCodeResult;
import com.ai.yuaicodemother.exception.BusinessException;
import com.ai.yuaicodemother.exception.ErrorCode;
import com.ai.yuaicodemother.model.enums.CodeGenTypeEnum;

/**
 * HTML 代码文件保存器
 *
 * @author yupi
 */
public class HtmlCodeFileSaverTemplate extends CodeFileSaverTemplate<HtmlCodeResult> {

    /**
     * 获取代码生成类型
     *
     * @return 代码生成类型枚举
     */
    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.HTML;
    }

    /**
     * 保存文件（具体实现交给子类）
     *
     * @param result      代码结果对象
     * @param baseDirPath 基础目录路径
     */
    @Override
    protected void saveFile(HtmlCodeResult result, String baseDirPath) {
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
    }

    @Override
    protected void validateInput(HtmlCodeResult result) {
        super.validateInput(result);
        // HTML 代码不能为空
        if (StrUtil.isBlank(result.getHtmlCode())) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "HTML 代码不能为空");
        }
    }
}
