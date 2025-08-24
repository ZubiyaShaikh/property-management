package com.mycompany.property_management.controller;

import com.mycompany.property_management.DTO.CalculatorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/calculator")
public class CalculatorController {

    //http://localhost:8080/api/v1/calculator/add?num1=4.5&num2=1.3
    @GetMapping("/add")
    public Double add(@RequestParam("num1") Double num1 ,@RequestParam("num2") Double num2 )
    {
          return (num1 + num2);
    }

    //http://localhost:8080/api/v1/calculator/sub/3.7/2.6
    @GetMapping("/sub/{num11}/{num22}") // path variable method , name same as parameter name in path variable
    public Double sub(@PathVariable("num11") Double num1 , @PathVariable("num22") Double num2 )
    {
        Double result = null;
        if(num1>num2)
            result = num1 - num2;
        else
            result = num2-num1;

        return result;

    }

    @PostMapping("/mul")
    public ResponseEntity<Double> multiply(@RequestBody CalculatorDto calculatorDto) // whatever we pass will be set into DTO variables
    {   Double result = null;
        result = CalculatorDto.getNum1() * CalculatorDto.getNum2();
        ResponseEntity<Double> responseEntity= new ResponseEntity<Double>(result , HttpStatus.CREATED);
       // return result;
        return responseEntity;
    }

}
