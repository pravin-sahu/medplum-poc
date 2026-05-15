package com.mb.common.service;

import org.springframework.stereotype.Service;

import com.mb.common.enums.ResultFlag;
import com.mb.common.exception.InvalidRequestException;

@Service
public class FlaggingService {

    public ResultFlag computeFlag(
            String resultValue,
            Double refRangeLow,
            Double refRangeHigh) {

        if (refRangeLow == null &&
                refRangeHigh == null) {

            return ResultFlag.NO_RANGE;
        }

        double numericResult;

        try {

            numericResult = Double.parseDouble(
                    resultValue.trim());

        } catch (NumberFormatException e) {

            throw new InvalidRequestException(
                    "Numeric result required");
        }

        if (numericResult < refRangeLow) {
            return ResultFlag.LOW;
        }

        if (numericResult > refRangeHigh) {
            return ResultFlag.HIGH;
        }

        return ResultFlag.NORMAL;
    }
}