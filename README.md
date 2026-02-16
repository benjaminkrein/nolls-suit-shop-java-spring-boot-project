# WESTERN GOVERNORS UNIVERSITY 

## D287 – JAVA FRAMEWORKS

Name: Benjamin Krein    
Course: D287 Java Frameworks    
Student ID: 011923730

### Git Repository URL
https://gitlab.com/wgu-gitlab-environment/student-repos/bkrein/d287-java-frameworks/-/tree/working_branch

### Repository Graph
https://gitlab.com/wgu-gitlab-environment/student-repos/bkrein/d287-java-frameworks/-/network/working_branch

### Task B.
___
#### **Objective:** Create a README file that includes notes describing where in the code to find the changes you made 
#### for each of parts C to J. Each note should include the prompt, file name, line number, and change.

1. Created a `README` file.

### Task C. 
___
#### Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.

_Note: Do not remove any elements that were included in the screen. You may add any additional 
elements you would like or any images, colors, and styles, although it is not required._

1. `mainscreen.html` Modifications: [mainscreen.html](src/main/resources/templates/mainscreen.html)
   - Line 14: Changed title to "Noll's Suit Shop"
      ```html
         <title>Noll's Suit Shop</title>
      ```
   - Line 19: Changed h1 to "Noll's Suit Shop"
      ```html
         <h1>Noll's Suit Shop</h1>
      ```
   - Line 21: Changed h2 "parts" to "Suit Separates"
      ```html
         <h2>Suit Separates</h2>
      ```
   - line 57: Changed h2 "products" to "Suits by Occasion"
      ```html
         <h2>Suits by Occasion</h2>
      ```
     
### Task D.  
___
#### Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
1. `about.html` created: [about.html](src/main/resources/templates/about.html)
   - Added company information and similar styling to `mainscreen`.
2. `AboutController` created: [AboutController](src/main/java/com/example/demo/controllers/AboutController.java)
   - Added @GetMapping annotation to handle HTTP GET requests to return the `about.html` page.
      ```java
         package com.example.demo.controllers;
      
         import org.springframework.stereotype.Controller;
         import org.springframework.web.bind.annotation.GetMapping;
      
         @Controller
         public class AboutController {
      
             @GetMapping("/about")
             public String about() {
                 return "about";
             }
         }
      ```
3. Added `About` navigation button on [mainscreen.html](src/main/resources/templates/mainscreen.html)
   - Lines 96-98:
      ```html
         <div style="text-align: center">
             <a th:href="@{/about}" class="btn btn-primary btn-sm mb-3">About</a>
         </div>
      ```
### Task E.  
___
#### Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

_Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part._

1. Added sample inventory to `bootstrap.java`: 5 parts, 5 products.
    - Lines 42-97:
    ```java
        //Task E: Add sample inventory for five suit parts      
        OutsourcedPart jackets = new OutsourcedPart(); //create an object from the OutsourcedPart class
        jackets.setName("Jackets"); //set the values
        jackets.setInv(28);
        jackets.setPrice(399.99);
        outsourcedPartRepository.save(jackets); //save to repository
        // (additional parts continued in bootstrap.java)
       
        //Task E: Add sample inventory for five suit products
        Product businessSuit = new Product("Business Suits", 1799.99, 30); //create an object from the Product class
        productRepository.save(businessSuit); //save to repository
        // (additional products continued in bootstrap.java)
    ```
2. Added condition statement for sample inventory to only be added when both the part and product lists are empty. [BootStrapData.java](src/main/java/com/example/demo/bootstrap/BootStrapData.java)
   - Line 41:
   ```java
      if(outsourcedPartRepository.count() == 0 && productRepository.count() == 0) {
    ```

### Task F.  
___
#### Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters: 

- The “Buy Now” button must be next to the buttons that update and delete products.
- The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
- Display a message that indicates the success or failure of a purchase.

1. Added a "Buy Now" button to the product list in `mainscreen.html` which calls the buyproduct method. [mainscreen.html](src/main/resources/templates/mainscreen.html)  
   - Line 89:
   ```java
      <a th:href="@{/buyproduct(productID=${tempProduct.id})}" class="btn btn-primary btn-sm mb-3">Buy Now</a>
   ```
2. Added `buyproduct` method to `AddProductController` to return message that indicates success or failure and decrements inventory by one for successful purchases. [AddProductController.java](src/main/java/com/example/demo/controllers/AddProductController.java)
   - Lines 177-206:
    ```java
    @GetMapping("/buyproduct")
    public String buyProduct(@RequestParam("productID") int theId, Model theModel) {
        //initialize the buyproduct bean through spring context
        ProductService productService = context.getBean(ProductServiceImpl.class);

        //create product object called product
        Product product = productService.findById(theId);

        //create variable to store the value of inventory
        int inv = product.getInv();

        //check to see if inv value is 0
        if (inv == 0) {
            //return failure page
            return "failurebuyproduct";
        }
        else {
            // reduce inv value by 1
            inv = (product.getInv() - 1);

            //set new value of product inventory
            product.setInv(inv);

            //save product with new inventory value
            productService.save(product);
        }

        //return confirmation page
        return "confirmationbuyproduct";
    }
    ```
3. Added `confirmationbuyproduct.html` to display a success message. [confirmationbuyproduct.html](src/main/resources/templates/confirmationbuyproduct.html)
4. Added `failurebuyproduct.html` to display a failure message. [failurebuyproduct.html](src/main/resources/templates/failurebuyproduct.html)

### Task G.  
___
#### Modify the parts to track maximum and minimum inventory by doing the following:

- Add additional fields to the part entity for maximum and minimum inventory.
- Modify the sample inventory to include the maximum and minimum fields.
- Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
- Rename the file the persistent storage is saved to.
- Modify the code to enforce that the inventory is between or at the minimum and maximum value.

1. Added max and min inventory fields to part entity. [Part.java](src/main/java/com/example/demo/domain/Part.java)
   - Lines 33-36: 
   ```java
     @Min(value = 0, message = "Minimum inventory value must be positive")
     int minInv;
     @Min(value = 0, message = "Maximum inventory value must be positive")
     int maxInv;
   ```
2. Added getter and setter methods for max and min inventory. [Part.java](src/main/java/com/example/demo/domain/Part.java)
   - Lines 99-105:
   ```java 
     public int getMinInv() { return minInv; }

     public void setMinInv(int minInv) { this.minInv = minInv; }

     public int getMaxInv() { return maxInv; }

     public void setMaxInv(int maxInv) { this.maxInv = maxInv; }
   ```
3. Added fields for max and min inventory on `mainscreen` page. [mainscreen.html](src/main/resources/templates/mainscreen.html)
   - Lines 38-39:
   ```java
      <th>Minimum Inventory</th>
      <th>Maximum Inventory</th>
   ```
   Lines 48-49: 
    ```java
      <td th:text="${tempPart.minInv}">1</td>
      <td th:text="${tempPart.maxInv}">1</td>
    ```
4. Modified the sample inventory to include the maximum and minimum fields. [BootStrapData.java](src/main/java/com/example/demo/bootstrap/BootStrapData.java)
   - Lines 47-48, 55-56, 63-64, 71-72,79-80:
   ```java
      jackets.setMinInv(1);
      jackets.setMaxInv(50);
   
      //continued in BootStrapData.java
   ```
5. Added additional text inputs to [OutsourcedPartForm.html](src/main/resources/templates/OutsourcedPartForm.html) and [InhousePartForm.html](src/main/resources/templates/InhousePartForm.html) so the user can set the maximum and minimum values. 
   - Lines 27-38 `OutsourcedPartForm`:
   ```java
        <p>Part Minimum Inventory <input type="text" th:field="*{minInv}" placeholder="Minimum Inventory" class="form-control mb-4 col-4"/></p>
        <p th:if="${#fields.hasErrors('minInv')}" th:errors="*{minInv}">Inventory Error</p>
   
        <p>Part Maximum Inventory <input type="text" th:field="*{maxInv}" placeholder="Maximum Inventory" class="form-control mb-4 col-4"/></p>
        <p th:if="${#fields.hasErrors('maxInv')}" th:errors="*{maxInv}">Inventory Error</p>
   
        <div th:if="${#fields.hasAnyErrors()}">
            <ul>
                <li th:each="err: ${#fields.allErrors()}"th:text="${err}">
                </li>
            </ul>
        </div>
   ```
   
6. Added labels for input fields in [OutsourcedPartForm.html](src/main/resources/templates/OutsourcedPartForm.html) and [InhousePartForm.html](src/main/resources/templates/InhousePartForm.html).
   Lines 17-30:
   ```java
      <p>Part Name <input type="text" th:field="*{name}" placeholder="Name" class="form-control mb-4 col-4"/></p>
      // continued in OutsourcedPartForm.html
   ```
   Lines 16-29: 
   ```java
      <p>Part Name <input type="text" th:field="*{name}" placeholder="Name" class="form-control mb-4 col-4"/></p>
      // continued in InhousePartForm.html
   ```
   
7. Renamed the file the persistent storage is saved to. [application.properties](src/main/resources/application.properties)
   - Line 6: 
   ```java
      spring.datasource.url=jdbc:h2:file:~/KreinDatabase_17
   ```
   
8. Added [InventoryValidator.java](src/main/java/com/example/demo/validators/InventoryValidator.java) to enforce that inventory is between or at the minimum and maximum value.
   - Lines 28-41:
   ```java
      @Override
      public boolean isValid(Part part, ConstraintValidatorContext constraintValidatorContext) {
        //create code to make sure that inventory is between min and max value
        if (part.getInv() > part.getMaxInv()) {
            //display error message when inv is greater than the max inv
            constraintValidatorContext.buildConstraintViolationWithTemplate("Solution: Fix your inventory, it is greater than the max inventory.").addConstraintViolation();
            return false;
        }
        else if (part.getInv() < part.getMinInv()) {
            //display error message when inv is less than the min inv
            constraintValidatorContext.buildConstraintViolationWithTemplate("Solution: Fix your inventory, it is less than the min inventory.").addConstraintViolation();
            return false;
        }
        return true;
   ```
   
9. Added [ValidInventoryParts.java](src/main/java/com/example/demo/validators/ValidInventoryParts.java) to return "Inventory Error" when necessary.
   - Lines 19-23: 
   ```java
      public @interface ValidInventoryParts {
         String message() default "Inventory Error.";
         Class<?> [] groups() default {};
         Class<? extends Payload> [] payload() default {};
      }
   ```

### Task H.  
___
#### Add validation for between or at the maximum and minimum fields. The validation must include the following:

- Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
- Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
- Display error messages when adding and updating parts if the inventory is greater than the maximum.

1. Updated error message for adding and updating parts if the inventory is less than the minimum. [InventoryValidator.java](src/main/java/com/example/demo/validators/InventoryValidator.java)
   - Line 38:
   ```java
      constraintValidatorContext.buildConstraintViolationWithTemplate("Warning: Part inventory cannot be lower than the minimum inventory requirement.").addConstraintViolation();
   ```
2. Updated to display an error message for low inventory warning when updating products lowers part inventory below the minimum. [EnufPartsValidator.java](src/main/java/com/example/demo/validators/EnufPartsValidator.java)
   - Line 36: 
   ```java
      if (p.getInv()<=(product.getInv()-myProduct.getInv()))return false;
   ```
3. Updated error message string. [ValidEnufParts.java](src/main/java/com/example/demo/validators/ValidEnufParts.java)
   - Line 20: 
   ```java
      String message() default "Warning: Low Inventory. Associated parts inventory cannot be lower than required minimum.";
   ```
4. Updated error message for adding and updating parts if the inventory is greater than the maximum. [InventoryValidator.java](src/main/java/com/example/demo/validators/InventoryValidator.java)
   - Line 33: 
   ```java
      constraintValidatorContext.buildConstraintViolationWithTemplate("Warning: Part inventory cannot be greater than the maximum inventory requirement.").addConstraintViolation();
   ```
5. Updated sample inventory. [BootStrapData.java](src/main/java/com/example/demo/bootstrap/BootStrapData.java)
6. Added name fields and "link to mainscreen" link in productForm.html. [productForm.html](src/main/resources/templates/productForm.html)
7. Redirect error message in save product screen after two seconds. [saveproductscreen.html](src/main/resources/templates/saveproductscreen.html)

### Task I.  
___
#### Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.
1. Created two unit tests for the minimum and maximum inventory values to the PartTest class. [PartTest.java](src/test/java/com/example/demo/domain/PartTest.java)
   - Lines 130-148:
   ```java
       @Test
       void testMinInv() {
           int minInv = 1;
           partIn.setMinInv(minInv);
           assertEquals(minInv, partIn.getMinInv());
   
           partOut.setMinInv(minInv);
           assertEquals(minInv, partOut.getMinInv());
       }
   
       @Test
       void testMaxInv() {
           int maxInv = 100;
           partIn.setMaxInv(maxInv);
           assertEquals(maxInv, partIn.getMaxInv());
           
           partOut.setMaxInv(maxInv);
           assertEquals(maxInv, partOut.getMaxInv());
       }
   ```

### Task J.  
___
#### Remove the class files for any unused validators in order to clean your code.
1. No unused validators, no class files removed. 
2. Updated `README.md`.

### Task K.  
___
#### Demonstrate professional communication in the content and presentation of your submission.