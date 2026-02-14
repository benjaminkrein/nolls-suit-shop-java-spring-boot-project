package com.example.demo.validators;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 *
 *
 *
 *
 */
public class InventoryValidator implements ConstraintValidator<ValidInventoryParts, Part> {
    @Autowired
    private ApplicationContext context;
    public static  ApplicationContext myContext;
    @Override
    public void initialize(ValidInventoryParts constraintAnnotation) {
        //ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Part part, ConstraintValidatorContext constraintValidatorContext) {
        //create code to make sure that inventory is between min and max value
        if (part.getInv() > part.getMaxInv()) {
            //display error message when inv is greater than the max inv
            constraintValidatorContext.buildConstraintViolationWithTemplate("Warning: Part inventory cannot be greater than the maximum inventory requirement.").addConstraintViolation();
            return false;
        }
        else if (part.getInv() < part.getMinInv()) {
            //display error message when inv is less than the min inv
            constraintValidatorContext.buildConstraintViolationWithTemplate("Warning: Part inventory cannot be lower than the minimum inventory requirement.").addConstraintViolation();
            return false;
        }
        return true;
    }
}
