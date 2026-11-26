package cn.sh.lz.annotation;

import cn.sh.lz.validation.DbpLessThanSbpValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = DbpLessThanSbpValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface DbpLessThanSbp {
    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    String message() default "dbp must less than sbp";
}


