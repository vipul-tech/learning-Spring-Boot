package com.learnngspringboot.practicespringboot_3.controller;

import java.io.IOException;
import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.learnngspringboot.practicespringboot_3.exception.CustomException;
import com.learnngspringboot.practicespringboot_3.exception.CustomException2;
import com.learnngspringboot.practicespringboot_3.exception.ErrorResponse;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api")
public class ProductController {
	
//	In this case, since there is no error message and status code is set, so the output will be internal server error.
	@GetMapping("/get-product")
	public String getProduct() {
		throw new NullPointerException("throwing null pointer exception from getProduct()");
	}
	
//	In this case, my return code "BAD_REQUEST" i.e. 400 and my error message is not shown in output, because we are not 
//	creating the ResponseEntity object, we are just returning the exception, some other class is creating the 
//	ResponseEntity object. 
	
//	If we need full control and don't want to rely on Exception Resolvers, then we have to create the 
//	ResponseEntity object. So, when we don't return ResponseEntity, then in Exception scenario, exception passes through 
//	each Resolver like "ExceptionHandlerExceptionResolver", "ResponseStatusExceptionResolver" and 
//	"DefaultHandlerExceptionResolver" in sequence.
	
//	Each Resolver set the proper status and message in HTTP response for exceptions which they are talking care of and
//	NullPointerException and CustomException all the 3 resolvers, do not understand, so status and message is not set.
//	So, when control reaches to "DefaultErrorAttributes" class, it fills the values in HTTP Response with default values.
	
	@GetMapping("/get-custom-product")
	public String getCustomProduct() {
		throw new CustomException(HttpStatus.BAD_REQUEST , "throwing custom exception from getCustomProduct()");
	}
	
	@GetMapping("/get-product2")
	public ResponseEntity<?> getProduct2() {
		try {
			throw new CustomException(HttpStatus.BAD_REQUEST , "throwing custom exception from getProduct2()");
		} catch(CustomException ex) {
			return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
		}
	}
	
	@GetMapping("/get-product3")
	public ResponseEntity<?> getProduct3() {
		try {
			throw new CustomException(HttpStatus.BAD_REQUEST , "throwing custom exception from getProduct3()");
		} catch(CustomException ex) {
			ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage(), ex.getStatus().value());
			return new ResponseEntity<>(errorResponse, ex.getStatus());
		} catch(Exception ex) {
			ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
			return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
//	ExceptionHandlerExceptionResolver is responsible for handling @ControllerAdvice and @ExceptionHandler annotation.
//	controller level exception handling
	
	@GetMapping("/get-custom-product2")
	public ResponseEntity<?> getCustomProduct2() {
		throw new IllegalArgumentException("throwing IllegalArgument exception from getCustomProduct2()");
	}
	
//	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<String> handleCustomException(IllegalArgumentException ex){
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
	@GetMapping("/get-custom-product3")
	public ResponseEntity<?> getCustomProduct3() {
		throw new CustomException(HttpStatus.BAD_REQUEST , "throwing custom exception from getCustomProduct3()");
	}
	
//	@ExceptionHandler(CustomException.class)
	public ResponseEntity<Object> handleCustomException2(CustomException ex){
		ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage(), ex.getStatus().value());
		return new ResponseEntity<>(errorResponse, ex.getStatus());
	}

	@GetMapping("/get-user-history")
	public ResponseEntity<?> getUserHistory() {
		throw new CustomException(HttpStatus.BAD_REQUEST , "throwing custom exception from getUserHistory()");
//		throw new IllegalArgumentException("throwing IllegalArgument exception from getUserHistory()");
	}
	
//	@ExceptionHandler({CustomException.class, IllegalArgumentException.class})
	public ResponseEntity<Object> handleCustomException3(Exception ex){
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
	@GetMapping("/get-product4")
	public ResponseEntity<?> getProduct4() {
		throw new CustomException(HttpStatus.BAD_REQUEST, "throwing custom exception from getProduct4()");
	}
	
//	@ExceptionHandler({CustomException.class})
	public void handleCustomException4(HttpServletResponse response ,Exception ex) throws IOException {
		response.sendError(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
	}

//	ResponseStatusExceptionResolver
//	Handles Uncaught exception annotated with @ResponseStatus annotation
	
	@GetMapping("/get-product5")
	public ResponseEntity<?> getProduct5(){
		throw new CustomException2("product5 is missing");
	}
	
	@GetMapping(path = "/get-product6")
    public ResponseEntity<?> getProduct6() {

        // your business logic and validations...

        throw new CustomException(HttpStatus.INTERNAL_SERVER_ERROR, "product6 is missing");
    }

//	Use-case 2: Used above an @ExceptionHandler method
//
//	Again, ResponseStatusExceptionResolver handles uncaught exceptions annotated with @ResponseStatus annotation.
//
//	But if used with @ExceptionHandler, then it will not be handled by ResponseStatusExceptionResolver; 
//	it will be handled by Spring request handling mechanism itself. But output appears to be of @ResponseStatus
	
//    @ExceptionHandler(CustomException.class)
//    @ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "Invalid Request Sent product6")
//    public ResponseEntity<Object> handleCustomException(CustomException e) {
//        return new ResponseEntity<>("you are not authorized product6", HttpStatus.FORBIDDEN);
//    }
    
//    So it's advisable not to use @ExceptionHandler and @ResponseStatus together to avoid confusion.

//    But if you have to, use it like below:
    
    
    @GetMapping(path = "/get-product7")
    public ResponseEntity<?> getProduct7() {

        //your business logic and validations...

        throw new CustomException(HttpStatus.INTERNAL_SERVER_ERROR, "Product7 is missing");
    }

    @ExceptionHandler(CustomException.class)
    @ResponseStatus(
        value = HttpStatus.BAD_REQUEST,
        reason = "Invalid Request Sent Product7"
    )
    public void handleCustomException7(CustomException e) {

        //do nothing here
    }
    
//    DefaultHandlerExceptionResolver handles spring framework related exceptions like 
//    MethodNotFound, NoResourceFound, etc..
}
