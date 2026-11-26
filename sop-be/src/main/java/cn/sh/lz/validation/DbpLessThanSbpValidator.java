package cn.sh.lz.validation;

import cn.sh.lz.annotation.DbpLessThanSbp;
import cn.sh.lz.contract.HasBloodPressure;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class DbpLessThanSbpValidator implements ConstraintValidator<DbpLessThanSbp, HasBloodPressure> {
    @Override
    public boolean isValid(HasBloodPressure request, ConstraintValidatorContext ctx) {
        if (request == null || request.getSbp() == null || request.getDbp() == null || request.getDbp() < request.getSbp()) {
            return true;
        }
        ctx.disableDefaultConstraintViolation();
        ctx.buildConstraintViolationWithTemplate(ctx.getDefaultConstraintMessageTemplate()).addPropertyNode("dbp").addConstraintViolation();
        return false;
    }
}
