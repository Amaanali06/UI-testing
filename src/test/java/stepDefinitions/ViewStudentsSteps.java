// ViewStudentsSteps.java
package stepDefinitions;



import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ViewStudentsPage;
import utils.DriverFactory;
import org.testng.Assert;

import java.util.List;

public class ViewStudentsSteps {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage;
    ViewStudentsPage viewPage;

    @Given("user is on the login page")
    public void user_is_on_login_page() {
        driver.get("http://webapps.tekstac.com:2121/");
    }

    @When("user logs in with valid credentials")
    public void login_with_valid_credentials() {
        loginPage = new LoginPage(driver);
        loginPage.login("admin", "admin123");
    }

    @When("user navigates to View All Students page")
    public void navigate_to_view_students() {
        viewPage = new ViewStudentsPage(driver);
        viewPage.clickViewAllStudents();
    }

    @Then("registered students table should be displayed")
    public void validate_student_table() {
        Assert.assertTrue(viewPage.isStudentTableVisible(), "Student table is not visible");
    }

    @Then("table should contain headers {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void validate_table_headers(String col1, String col2, String col3, String col4, String col5, String col6, String col7, String col8) {
        List<String> headers = viewPage.getTableHeaders();
        Assert.assertTrue(headers.contains(col1), "Missing header: " + col1);
        Assert.assertTrue(headers.contains(col2), "Missing header: " + col2);
        Assert.assertTrue(headers.contains(col3), "Missing header: " + col3);
        Assert.assertTrue(headers.contains(col4), "Missing header: " + col4);
        Assert.assertTrue(headers.contains(col5), "Missing header: " + col5);
        Assert.assertTrue(headers.contains(col6), "Missing header: " + col6);
        Assert.assertTrue(headers.contains(col7), "Missing header: " + col7);
        Assert.assertTrue(headers.contains(col8), "Missing header: " + col8);
    }

    @Then("at least one student record should be displayed in the table")
    public void validate_student_records_present() {
        int count = viewPage.getStudentRecordCount();
        System.out.println("Student count: " + count);
        Assert.assertTrue(count > 0, "No student records found!");
    }

    @Then("each {string} should be in valid email format")
    public void validate_email_column(String column) {
        // Email Id = 4th column
        List<String> emails = viewPage.getColumnValues(4);
        for (String email : emails) {
            Assert.assertTrue(viewPage.isValidEmail(email), "Invalid email: " + email);
        }
    }

    @Then("each Department Name value should not be empty")
    public void validate_department_not_empty() {
        // Department Name = 6th column
        List<String> depts = viewPage.getColumnValues(6);
        for (String dept : depts) {
            Assert.assertFalse(dept.isEmpty(), "Empty Department found!");
        }
    }

    @Then("each {string} should be between 0.0 and 10.0 inclusive")
    public void validate_cgpa(String column) {
        // CGPA = 5th column
        List<String> cgpas = viewPage.getColumnValues(5);
        for (String cgpa : cgpas) {
            Assert.assertTrue(viewPage.isValidCGPA(cgpa), "Invalid CGPA: " + cgpa);
        }
    }

    @Then("each Mobile Number should be exactly 10 digits and numeric")
    public void validate_mobile_number() {
        // Mobile Number = 3rd column
        List<String> mobiles = viewPage.getColumnValues(3);
        for (String mob : mobiles) {
            Assert.assertTrue(viewPage.isValidMobile(mob), "Invalid Mobile: " + mob);
        }
    }
}







/*
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ViewStudentsPage;
import utils.DriverFactory;
import org.testng.Assert;

import java.util.List;

public class ViewStudentsSteps {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage;
    ViewStudentsPage viewPage;

    @Given("user is on the login page")
    public void user_is_on_login_page() {
        driver.get("http://webapps.tekstac.com:2121/");
    }

    @When("user logs in with valid credentials")
    public void login_with_valid_credentials() {
        loginPage = new LoginPage(driver);
        loginPage.login("admin", "admin123");
    }

    @When("user navigates to View All Students page")
    public void navigate_to_view_students() {
        System.out.println("Navigating to View All Students...");
        viewPage = new ViewStudentsPage(driver);
        viewPage.clickViewAllStudents();
    }

    @Then("registered students table should be displayed")
    public void validate_student_table() {
        Assert.assertTrue(viewPage.isStudentTableVisible(), "Student table is not visible");
    }

    @Then("table should contain headers {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void validate_table_headers(String col1, String col2, String col3, String col4, String col5, String col6, String col7, String col8) {
        List<String> headers = viewPage.getTableHeaders();
        Assert.assertTrue(headers.contains(col1), "Missing header: " + col1);
        Assert.assertTrue(headers.contains(col2), "Missing header: " + col2);
        Assert.assertTrue(headers.contains(col3), "Missing header: " + col3);
        Assert.assertTrue(headers.contains(col4), "Missing header: " + col4);
        Assert.assertTrue(headers.contains(col5), "Missing header: " + col5);
        Assert.assertTrue(headers.contains(col6), "Missing header: " + col6);
        Assert.assertTrue(headers.contains(col7), "Missing header: " + col7);
        Assert.assertTrue(headers.contains(col8), "Missing header: " + col8);
    }


    @Then("at least one student record should be displayed in the table")
    public void validate_student_records_present() {
        Assert.assertTrue(viewPage.getStudentRecordCount() > 0, "No student records found!");
    }

    @Then("each {string} should be in valid email format")
    public void validate_email_column(String column) {
        // Email is 4th column
        List<String> emails = viewPage.getColumnValues(4);
        for (String email : emails) {
            Assert.assertTrue(viewPage.isValidEmail(email), "Invalid email: " + email);
        }
    }

    @Then("each Department Name value should not be empty")
    public void validate_department_not_empty() {
        // Department is 6th column
        List<String> departments = viewPage.getColumnValues(6);
        for (String dept : departments) {
            Assert.assertFalse(dept.isEmpty(), "Empty Department found!");
        }
    }

    @Then("each {string} should be between 0.0 and 10.0 inclusive")
    public void validate_cgpa(String column) {
        // CGPA is 5th column
        List<String> cgpas = viewPage.getColumnValues(5);
        for (String cgpa : cgpas) {
            Assert.assertTrue(viewPage.isValidCGPA(cgpa), "Invalid CGPA: " + cgpa);
        }
    }

    @Then("each Mobile Number should be exactly 10 digits and numeric")
    public void validate_mobile_number() {
        // Mobile is 3rd column
        List<String> mobiles = viewPage.getColumnValues(3);
        for (String mob : mobiles) {
            Assert.assertTrue(viewPage.isValidMobile(mob), "Invalid Mobile: " + mob);
        }
    }
}

*/





