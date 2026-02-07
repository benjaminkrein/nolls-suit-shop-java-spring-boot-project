# WESTERN GOVERNORS UNIVERSITY 

## D287 – JAVA FRAMEWORKS

Name: Benjamin Krein    
Course: D287 Java Frameworks    
Student ID: 

### Git Repository URL
https://gitlab.com/wgu-gitlab-environment/student-repos/bkrein/d287-java-frameworks.git

### Repository Graph
https://gitlab.com/wgu-gitlab-environment/student-repos/bkrein/d287-java-frameworks/-/network/working_branch

### Task B.
___
Create a README file that includes notes describing where in the code to find the changes you made 
for each of parts C to J. Each note should include the prompt, file name, line number, and change.
~~~
    - Created a README file
~~~
### Task C. 
___
Customize the HTML user interface for your customer’s application. The user interface should 
include the shop name, the product names, and the names of the parts.

Note: Do not remove any elements that were included in the screen. You may add any additional 
elements you would like or any images, colors, and styles, although it is not required.

~~~
mainscreen.html Modifications: src/main/resources/templates/mainscreen.html
    - Line 14: Changed title to "Noll's Suit Shop"
    - Line 19: Changed h1 to "Noll's Suit Shop"
    - Line 21: Changed h2 "parts" to "Suit Separates"
    - line 54: Changed h2 "products" to "Suits by Occasion"
~~~
### Task D.  
___
Add an “About” page to the application to describe your chosen customer’s company to web viewers 
and include navigation to and from the “About” page and the main screen.


### Task E.  
___
Add a sample inventory appropriate for your chosen store to the application. You should have 
five parts and five products in your sample inventory and should not overwrite existing data 
in the database.

    Note: Make sure the sample inventory is added only when both the part and product lists 
    are empty. When adding the sample inventory appropriate for the store, the inventory is 
    stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.

### Task F.  
___
Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the 
following parameters: 

    • The “Buy Now” button must be next to the buttons that update and delete products.
    • The button should decrement the inventory of that product by one. It should not 
       affect the inventory of any of the associated parts.
    • Display a message that indicates the success or failure of a purchase.

### Task G.  
___
Modify the parts to track maximum and minimum inventory by doing the following:

    •  Add additional fields to the part entity for maximum and minimum inventory.
    •  Modify the sample inventory to include the maximum and minimum fields.
    •  Add to the InhousePartForm and OutsourcedPartForm forms additional text 
        inputs for the inventory so the user can set the maximum and minimum values.
    •  Rename the file the persistent storage is saved to.
    •  Modify the code to enforce that the inventory is between or at the minimum 
        and maximum value.

### Task H.  
___
Add validation for between or at the maximum and minimum fields. The validation must include the 
following:
    
    •  Display error messages for low inventory when adding and updating parts if the inventory 
        is less than the minimum number of parts.
    •  Display error messages for low inventory when adding and updating products lowers the 
        part inventory below the minimum.
    •  Display error messages when adding and updating parts if the inventory is greater than 
        the maximum.

### Task I.  
___
Add at least two unit tests for the maximum and minimum fields to the PartTest class in the 
test package.

### Task J.  
___
Remove the class files for any unused validators in order to clean your code.

### Task K.  
___
Demonstrate professional communication in the content and presentation of your submission.