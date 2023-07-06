JAVA FRAMEWORKS
D287
Student: Nathaniel Allen
Date of Submission: 04/14/2023

This is a compilation of the changes that were made to the project, in order of how they occurred. This document was created in tandem with the changes that were made. 

NOTES: Some changes occurred either prior to or after the section (A-J) that they were listed in. (When this happened, a note was made.) A merge request has not yet been submitted on GitLab, because there was no direction to doso in the instructions.

Clone
The project was cloned to the IntelliJ IDEA IDE using the instructions provided by WGU. Used “working_branch” branch of main project for changes. (Note: No merge request has yet been submitted to GitLab, because this was not directed in the instructions.)

Compiler
Maven from the Apache Maven Project was used to compile and locally host the project during this implementation. More documentation and information can be found at the project website: https://maven.apache.org/
Henceforth in the documentation, this will be referred to simply as “Maven”

Type of business
It was decided to make the business a coffee shop named “Nate’s Rise & Grind Coffee”. This seemed like a business that would compliment this project due to needing ingredients (“parts”) to make drinks. (“products”)

NOTE: The lines listed for each file were the lines AT THE TIME THE CHANGES WERE IMPLEMENTED. Subsequent changes to the files (as outlined in subsequent steps) may have altered the files so that the lines will move up or down and not be numbered the same in the final version of the file. Stepping through the previous iterations of the file through the git history would be the only way to see the file at the time prior to a change being manifested.

Project Steps:
Section C:
Edited mainscreen
Per the instructions for part C, the mainscreen.html file was edited. The title contained within the <title> tag was edited to be “Nate’s Rise & Grind Coffee”, the header contained within the <h1> tag was edited to be ““Nate’s Rise & Grind Coffee”, the “Parts” section (<h2>) was changed to be titled “Ingredients (i.e. "Parts")”, and the “Products” section (<h2>) was changed to be titled “Drinks (i.e. "Products")”.
Filename: \src\main\resources\templates\mainscreen.html
Line number: 14
Change: to “Nate’s Rise & Grind Coffee”
Line number: 19
Change: to “Nate’s Rise & Grind Coffee”
Line number: 21
Change: from “Parts” to “Ingredients (i.e. "Parts")”
Line number: 53
Change: from “Products” to “Drinks (i.e. "Products")”
Add/commit/push changes to working_branch via git.

Section D
About page
An “About” page (about.html) was added as requested. 
Filename: \src\main\resources\templates\about.html
Line number: All
Change: All content added

Navigation to/from the About page from the main page was added, as requested.
Filename: \src\main\resources\templates\mainscreen.html
Line number: 89
Change: Added “<div><a th:href="@{/about}" class="btn btn-primary btn-sm mb-3">About Nate's Rise & Grind Coffee</a></div>”
Filename: \src\main\resources\templates\about.html
Line number: 24
Change: Added “<div><a th:href="@{/mainscreen}" class="btn btn-primary btn-sm mb-3">Back to Main Screen</a></div>”

To facilitate navigation, added mapping information to MainScreenControllerr.java file.
Filename: \src\main\java\com\example\demo\controllers\MainScreenControllerr.java
Line number: 56 to 59
Change: Added:
public String showAboutPage(Model model) {
    return "about";
}

Tested
Used Maven to build and run spring-boot, tested the buttons that were added. Navigation to/from About page from main page was confirmed. 
Add/commit/push changes to working_branch via git.


Section E
Added five “parts” (in the case of the coffee shop, “ingredients”) and five “products” (in the case of the coffee shop, “drinks”). These were added into the MainScreenControllerr.java file using the addSampleInventory() method. This was utilized because te MainScreenControllerr class is responsible for handling the main screen and its associated logic and adding the sample inventory is a part of that logic.
Filename: \src\main\java\com\example\demo\controllers\MainScreenControllerr.java
Line numbers: 61 to 89
Change: Added:
private void addSampleInventory() {
    if (partService.listAll("").isEmpty() && productService.listAll("").isEmpty()) {
        // Create and save sample ingredients (parts)
        Part espresso = new Part("Espresso", 1.0, 500);
        Part milk = new Part("Milk", 0.5, 1000);
        Part whippedCream = new Part("Whipped Cream", 0.25, 200);
        Part chocolateSyrup = new Part("Chocolate Syrup", 0.75, 300);
        Part caramelSyrup = new Part("Caramel Syrup", 0.75, 300);

        partService.save(espresso);
        partService.save(milk);
        partService.save(whippedCream);
        partService.save(chocolateSyrup);
        partService.save(caramelSyrup);

        // Create and save sample drinks (products)
        Product americano = new Product("Americano", 3.0, 10);
        Product cappuccino = new Product("Cappuccino", 4.0, 12);
        Product mocha = new Product("Mocha", 4.5, 8);
        Product hotChocolate = new Product("Hot Chocolate", 3.5, 15);
        Product caramelLatte = new Product("Caramel Latte", 4.5, 10);

        productService.save(americano);
        productService.save(cappuccino);
        productService.save(mocha);
        productService.save(hotChocolate);
        productService.save(caramelLatte);
    }
}

When compiling with Maven, an error was found that required the Part.java file to be modified and remove the “abstract” keyword from the class definition of “Part” to remove the error.
Filename: \src\main\java\com\example\demo\domain\Part.java
Line number: 22
Change: removed “abstract”, changing line from “public abstract class Part…” to “public class Part…”
After change was implemented, Maven showed no errors.
Add/commit/push changes to working_branch via git.


Section F
Buy Now Button
A “Buy Now” button for products was added to the html file next to the “Update” and “Delete” buttons, as instructed. 
Filename: \src\main\resources\templates\mainscreen.html
Line: 85
Change: Added the following code to create a “Buy Now” button: 
<a th:href="@{/buynow(productID=${tempProduct.id})}" class="btn btn-success btn-sm mb-3">Buy Now</a>

A new method was added to the MainScreenControllerr.java file to handle the “Buy Now” request.
Filename: \src\main\java\com\example\demo\controllers\MainScreenControllerr.java
Line: 93 to 105
Change: Added the following code:
@GetMapping("/buynow")
public String buyNow(@RequestParam("productID") int productID, Model model, RedirectAttributes redirectAttributes) {
    Product product = productService.findById(productID);
    if (product != null && product.getInv() > 0) {
        product.setInv(product.getInv() - 1);
        productService.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Purchase successful!");
    } else {
        redirectAttributes.addFlashAttribute("errorMessage", "Purchase failed: Product not available or out of stock.");
    }

    return "redirect:/mainscreen";
}

Re-compiled and tested functionality in application which worked as intended by decreasing inventory correctly.
Add/commit/push changes to working_branch via git.

After part F
At this point, since the instructions had not called for it yet, some of the wording was altered to be more applicable to a coffee shop.
Filename: \src\main\resources\templates\mainscreen.html
Line number: 30 & 31
Change: Changed “Add Inhouse Part” to “Add In-Store Ingredient”. Changed “Add Outsourced Part” to “Add Special Order Ingredient”.
Filename: \src\main\resources\templates\InhousePartForm.html
Line number: 6
Change: “Part Form” to “Ingredient Form”
Filename: \src\main\resources\templates\InhousePartForm.html
Line number: 10
Change: “Inhouse Part Detail” to “In-Store Ingredient Detail”
Filename: \src\main\resources\templates\OutsourcedPartForm.html
Line number: 6
Change: “Part Form” to “Ingredient Form”
Filename: \src\main\resources\templates\OutsourcedPartForm.html
Line number: 10
Change: “Outsourced Part Detail” to “Special Order Ingredient Detail”
Add/commit/push changes to working_branch via git.

Part G
Per the instructions to add additional fields to the part entity for maximum and minimum inventory, in the Part.java file, two new fields were added, “maxInv” and “minInv”. Other associated changes to the file were also made for correct functionality.
Filename: \src\main\java\com\example\demo\domain\Part.java
Line numbers: 31 to 36
Change: Added the following:
    @Column
    private Integer maxInv;
    @Column
    private Integer minInv;
Filename: \src\main\java\com\example\demo\domain\Part.java
Line number: 46
Change: “public Part(String name, double price, int inv) {“ to “public Part(String name, double price, int inv, Integer maxInv, Integer minInv) {“
Filename: \src\main\java\com\example\demo\domain\Part.java
Line numbers: 50-51
Change: Added:
        this.maxInv = maxInv;
        this.minInv = minInv;
Filename: \src\main\java\com\example\demo\domain\Part.java
Line number: 54
Change: “public Part(long id, String name, double price, int inv) {“ to “public Part(long id, String name, double price, int inv, Integer maxInv, Integer minInv) {“
Filename: \src\main\java\com\example\demo\domain\Part.java
Line numbers: 59-60
Change: Added:
        this.maxInv = maxInv;
        this.minInv = minInv;
Filename: \src\main\java\com\example\demo\domain\Part.java
Line numbers:102-118
Change: Added for getter and setter methods:
    // Add getter and setter methods for maxInv and minInv
    public Integer getMaxInv() {
        return maxInv;
    }

    public void setMaxInv(Integer maxInv) {
        this.maxInv = maxInv;
    }

    public Integer getMinInv() {
        return minInv;
    }

    public void setMinInv(Integer minInv) {
        this.minInv = minInv;
    }

Per the instructions, added maximum and minimum inventory levels to all of the sample parts.
Filename: \src\main\java\com\example\demo\controllers\MainScreenControllerr.java
Line: 66 to 70
Change: Initial:
Part espresso = new Part("Espresso", 1.0, 500);
Part milk = new Part("Milk", 0.5, 1000);
Part whippedCream = new Part("Whipped Cream", 0.25, 200);
Part chocolateSyrup = new Part("Chocolate Syrup", 0.75, 300);
Part caramelSyrup = new Part("Caramel Syrup", 0.75, 300);
New:
Part espresso = new Part("Espresso", 1.0, 500, 1000, 100);
Part milk = new Part("Milk", 0.5, 1000, 5000, 100);
Part whippedCream = new Part("Whipped Cream", 0.25, 200, 1000, 20);
Part chocolateSyrup = new Part("Chocolate Syrup", 0.75, 300, 1000, 50);
Part caramelSyrup = new Part("Caramel Syrup", 0.75, 300, 1000, 50);

Per the instructions, added additional text inputs for the inventory in the InhousePartForm and OutsourcedPartForm forms.
Filename: \src\main\resources\templates\InhousePartForm.html
Lines: 23-25
Change: Added:
<p><input type="text" th:field="*{maxInv}" placeholder="Max Inventory" class="form-control mb-4 col-4"/></p>
<p><input type="text" th:field="*{minInv}" placeholder="Min Inventory" class="form-control mb-4 col-4"/></p>
Filename: \src\main\resources\templates\OutsorcedPartForm.html
Lines: 24-26
Change: Added:
<p><input type="text" th:field="*{maxInv}" placeholder="Max Inventory" class="form-control mb-4 col-4"/></p>
<p><input type="text" th:field="*{minInv}" placeholder="Min Inventory" class="form-control mb-4 col-4"/></p>

Per the instructions, the file that the persistent storage was saved to was renamed.
Filename: \src\main\resources\application.properties
Line: 6
Change: “spring.datasource.url=jdbc:h2:file:~/spring-boot-h2-db102” changed to “spring.datasource.url=jdbc:h2:file:~/spring-boot-h2-db-new”

Per the instructions, code was modified to enforce that the inventory is between or at the minimum and maximum values. To accomplish this, a new package named “exceptions” was created and a new file named InvalidInventoryException.java was created to handle this operation. By organizing the exception classes in a separate package, the project’s structure is kept clean and easier to maintain.
Filename: \src\main\java\com\example\demo\service\PartServiceImpl.java
Line: 11
Change: Added: “import com.example.demo.exceptions.InvalidInventoryException; //Importing exceptions, specifically for Min/Max inventory”
Filename: \src\main\java\com\example\demo\service\PartServiceImpl.java
Lines: 69-77
Change: Added:
@Override
public void save(Part thePart) {
    if (thePart.getInv() < thePart.getMinInv() || thePart.getInv() > thePart.getMaxInv()) {
        throw new InvalidInventoryException("Inventory should be between minimum and maximum inventory values.");
    }
    partRepository.save(thePart);
}

Filename: \src\main\java\com\example\demo\exceptions\InvalidInventoryException.java
Lines: All
Change: Created the file, with this input:
package com.example.demo.exceptions;

public class InvalidInventoryException extends RuntimeException {
    public InvalidInventoryException(String message) {
        super(message);
    }
}

After the changes, the application was recompiled and locally hosted with Maven. During this process, it was discovered that the sample inventory was not properly populating. Two small changes were made to the MainScreenController.java file was made which seemed to correct the issue.
File: \src\main\java\com\example\demo\controllers\MainScreenControllerr.java
Line: 16
Change: Added: “import javax.annotation.PostConstruct;”
File: \src\main\java\com\example\demo\controllers\MainScreenControllerr.java
Line: 64
Change: Added: “@PostConstruct”

Additionally, the ingredient button was simplified to one button, simply “Add Ingredient” since all ingredients will be at the coffee shop for simplicity.
File: \src\main\resources\templates\mainscreen.html
Line: 30, 31
Change: deleted line 30, changed line 341 from “Add Special Order Ingredient” to just “Add Ingredient”
File: \src\main\resources\templates\OutsourcedPartForm.html
Line: 6, 10, 28
Change: Changed wording to be generic ingredient Form and Ingredient Detail. Commented out Company name, since irrelevant.

Add/commit/push changes to working_branch via git.


After Section G:
After completing section G, it was noticed that the error handling for inventory values between minimum and maximum were not being handled correctly. Therefore, an inventory_error.html file was added and error handling was checked/implemented in two places. Also, wording was added for the fields to inform the user as to what each entry is used for.

File: \src\main\resources\templates\inventory_error.html
Lines: All
Change: created file
File: \src\main\java\com\example\demo\controllers\AddOutsourcedPartController.java
Lines: 19, 20
Change: Added imports:
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.demo.exceptions.InvalidInventoryException;
File: \src\main\java\com\example\demo\controllers\AddOutsourcedPartController.java
Line: 61-65
Change: Added Exception Handler code:
@ExceptionHandler(InvalidInventoryException.class)
public String handleInvalidInventoryException(InvalidInventoryException exception, Model model) {
    model.addAttribute("errorMessage", exception.getMessage());
    return "inventory_error";
}
File: \src\main\resources\templates\OutsourcedPartForm.html
Lines: 17, 19, 22, 25, 26
Change: Added “Name of Ingredient:<br>”, “Price: :<br>”, “Inventory: :<br>”, “Max Inventory allowed: :<br>”, and “Min Inventory allowed: :<br>” to aid user in field navigation
File: \src\main\resources\templates\productForm.html
Lines: 17, 19, 22
Change: Added “Product Name:<br>”, “Price: :<br>”, and “Inventory: :<br>” to aid user in field navigation.
Add/commit/push changes to working_branch via git.

Part H
Relevant parts of H seemingly had been completed in previous sections. An error message for low or high inventory was previously added in case the inventory was above the maximum or below the minimum level set by the user. 
Additionally, upon review it was discovered that the “Buy Now” button was not displaying a success or failure message as requested in part F. Alterations to the files mainscreen.html and MainScreenControllerr.java fixed this and made it so if the “Buy Now” button is pressed, then the user is redirected to a success (confirmation.html) or failure (buyerror.html) page as directed.
File: \src\main\resources\templates\confirmation.html
Lines: All
Changes: File created
File: \src\main\resources\templates\buyerror.html
Lines: All
Changes: File created
File: \src\main\resources\templates\mainscreen.html
Line: 85
Changes: Changed “Buy Now” button code to: “<a th:href="@{/buynow(productID=${tempProduct.id})}" class="btn btn-success">Buy Now</a>”
File: \src\main\java\com\example\demo\controllers\MainScreenControllerr.java
Lines: 101-110
Changes: Changed @GetMapping to utilize confirmation (confirmation.html) if buy is successful or error (buyerror.html) if stock is 0:
@GetMapping("/buynow")
public String buyNow(@RequestParam("productID") int productID, Model model) {
    Product product = productService.findById(productID);
    if (product != null && product.getInv() > 0) {
        product.setInv(product.getInv() - 1);
        productService.save(product);
        return "confirmation";
    }
    return "buyerror";
}

Add/commit/push changes to working_branch via git.

It was discovered that there was no error handling for if a new product was added which contained an ingredient (“part”) that caused that ingredient to fall below the minimum stock level. Error handling was added by creating a custom errorPage.html
File: \src\main\resources\templates\errorPage.html
Lines: All
Changes: File created
File: \src\main\java\com\example\demo\controllers\AddProductController.java
Lines: 178-183
Changes: Exception Error Handler.
Code:
@ExceptionHandler(InvalidInventoryException.class)
public String handleInvalidInventoryException(InvalidInventoryException e, Model model) {
    model.addAttribute("errorMessage", e.getMessage());
    return "errorPage";
}

Additional cosmetic editing of several html pages was completed at this point. Addition of the bootstrap CSS file, buttons instead of text links to return to main screen, and more visually appealing forms for data entry were done to files: about.html, buyerror.html, confirmation.html, errorPage.html, inventory_error.html, OutsourcedPartForm.html, and productForm.html.
Files: several in \src\main\resources\templates\ including about.html, buyerror.html, confirmation.html, errorPage.html, inventory_error.html, OutsourcedPartForm.html, and productForm.html
Lines: header section, button area, and form field locations in all files
Changes: Cosmetic addition of bootstrap CSS file, change to buttons instead of text links for main screen return, and more visually appealing forms for data entry.

Part I
Two unit tests for the maximum and minimum fields were added to the PartTest class in the test package, per the instructions.
File: \src\test\java\com\example\demo\domain\PartTest.java
Lines: 160-194
Changes: Addition of unit test code:
@Test
void getMaxInv() {
    int max = 10;
    partIn.setMaxInv(max);
    assertEquals(max, partIn.getMaxInv());
    partOut.setMaxInv(max);
    assertEquals(max, partOut.getMaxInv());
}

@Test
void setMaxInv() {
    int max = 10;
    partIn.setMaxInv(max);
    assertEquals(max, partIn.getMaxInv());
    partOut.setMaxInv(max);
    assertEquals(max, partOut.getMaxInv());
}

@Test
void getMinInv() {
    int min = 1;
    partIn.setMinInv(min);
    assertEquals(min, partIn.getMinInv());
    partOut.setMinInv(min);
    assertEquals(min, partOut.getMinInv());
}

@Test
void setMinInv() {
    int min = 1;
    partIn.setMinInv(min);
    assertEquals(min, partIn.getMinInv());
    partOut.setMinInv(min);
    assertEquals(min, partOut.getMinInv());
}

Add/commit/push changes to working_branch via git.

Part J
Per the instructions, class files for any unusued validators were to be removed in order to clean the code. The most efficient way to do this is to find any unusued validator .java files and remove them. Then, upon recompiling the project, any corresponding .class files for the deleted source files would be removed. 
There were six total validator files located in the “validators” location at \src\main\java\com\example\demo\validators\
These were the six validator files: DeletePartValidator.java, EnufPartsValidator.java, PriceProductValidator.java, ValidDeletePart.java, ValidEnufParts.java, and ValidProductPrice.java
In the IDE that was instructed to be used in the instructions (IntelliJ IDEA) the path was navigated to, and each file of the six listed above were tested. (right click, find usages, or Alt+F7) Of the six validator files, only one, DeletePartValidator.java was not found to be in use anywhere in the project by the IDE. Per the instructions, this was the only one to be removed since it was the only validator not in use.
After this deletion, the project was recompiled again with Maven and all functionality seemed to still be intact. Upon checking, the DeletePartValidator class had been deleted upon recompilation.

File: \src\main\java\com\example\demo\validators\DeletePartValidator.java
Lines: All
Change: File deleted per instructions to remove unused validator classes. Per above, this was the only unused validator class according to IntelliJ IDEA. After removal, during the recompilation process by Maven, the associated class file was removed.

Add/commit/push changes to working_branch via git.

Add this (above text) to newly created README.md file, per part B instructions.

Part K
Subsequent to the addition of this to a README file, the project will be exported from the IDE as a ZIP file which will be submitted with the repository branch history file and the URL to the git repository for evaluation.


Re-Submission
Per the feedback from the first submission, the following are the subsequent changes made to the project.
The addition of an in-store inventory of ingredients (“parts”) and the separation of labeling of this page from the outsourced inventory of ingredients (“parts”). 
File: \src\main\resources\templates\InhousePartForm.html
Lines: Many
Change: Bring up to the same standard as the previously edited OutsourcedPartForm.html and made uniform.
File: \src\main\resources\templates\OutsourcedPartForm.html
Lines: 9, 13
Change: Relabeled as “Outsourced Ingredient (“Part”)”.
File: \src\main\resources\templates\mainscreen.html
Lines: 30, 31
Change: Changed the button labeling to lead to “In Store” and “Outsourced”.

Correcting the placement of the error message feedback from the first submission: “When entering invalid information, the error message should display below the field as shown in the user guide.” 
Error message moved inside of existing <div> tag to move underneath the proper field.
File: \src\main\resources\templates\InhousePartForm.html
Lines: 25-35
Change: Moved error messages for price and inventory into the <div> tag to place message underneath the proper field.
File: \src\main\resources\templates\OutsourcedPartForm.html
Lines: 25-34
Change: Moved error messages for price and inventory into the <div> tag to place message underneath the proper field.

Updated the README file to include all of this additional information present here.

Add/commit/push changes to working_branch via git.

