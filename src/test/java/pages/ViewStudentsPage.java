package pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ViewStudentsPage {
    WebDriver driver;

    By studentBox = By.id("student");
    By viewAllStudentsMenu = By.id("viewAllStudentLink");
    By table = By.id("viewTable");

    public ViewStudentsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickViewAllStudents() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(studentBox)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewAllStudentsMenu)).click();
    }

    public boolean isStudentTableVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(table)).isDisplayed();
    }

    public List<String> getTableHeaders() {
        // Headers are <td> in first <tr>
        List<WebElement> headers = driver.findElements(By.xpath("//table[@id='viewTable']//tr[1]/td"));
        List<String> headerTexts = new ArrayList<>();
        for (WebElement header : headers) {
            headerTexts.add(header.getText().trim());
        }
        return headerTexts;
    }

    public int getStudentRecordCount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> rows = wait.until(ExpectedConditions
                .visibilityOfAllElementsLocatedBy(By.xpath("//table[@id='viewTable']//tr[position()>1]")));
        return rows.size();
    }
    public List<String> getColumnValues(int columnIndex) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Select only visible rows with data, skip empty cells or header row
        List<WebElement> cells = wait.until(ExpectedConditions
                .visibilityOfAllElementsLocatedBy(By.xpath(
                    "//table[@id='viewTable']//tr[position()>1]/td[" + columnIndex + "][normalize-space() != '']"
                )));
        List<String> values = new ArrayList<>();
        for (WebElement cell : cells) {
            String text = cell.getText().trim();
            if(!text.isEmpty()) {   // skip any accidental blank
                values.add(text);
            }
        }
        return values;
    }


   /* public List<String> getColumnValues(int columnIndex) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> cells = wait.until(ExpectedConditions
                .visibilityOfAllElementsLocatedBy(By.xpath("//table[@id='viewTable']//tr[position()>1]/td[" + columnIndex + "]")));
        List<String> values = new ArrayList<>();
        for (WebElement cell : cells) {
            values.add(cell.getText().trim());
        }
        return values;
    }
    */

    // Validators
    public boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public boolean isValidCGPA(String cgpaStr) {
        try {
            double cgpa = Double.parseDouble(cgpaStr);
            return cgpa >= 0 && cgpa <= 10;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean isValidMobile(String mobile) {
        return mobile.matches("\\d{10}");
    }
}









/*
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ViewStudentsPage {
    WebDriver driver;

    By studentBox = By.id("student");
    By viewAllStudentsMenu = By.id("viewAllStudentLink");
    By table = By.id("viewTable");

    public ViewStudentsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickViewAllStudents() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(studentBox)).click();
        System.out.println("Clicked on Student button...");
        wait.until(ExpectedConditions.elementToBeClickable(viewAllStudentsMenu)).click();
        System.out.println("Clicked on View All Student menu...");
    }

    public boolean isStudentTableVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(table)).isDisplayed();
    }

    public List<String> getTableHeaders() {
        // Use td instead of th
        List<WebElement> headers = driver.findElements(By.xpath("//table[@id='viewTable']//tr[1]/td"));
        List<String> headerTexts = new ArrayList<>();
        for (WebElement header : headers) {
            headerTexts.add(header.getText().trim());
        }
        return headerTexts;
    }


    public int getStudentRecordCount() {
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='viewTable']//tr[position()>1]"));
        return rows.size();
    }

    public List<String> getColumnValues(int columnIndex) {
        List<WebElement> cells = driver.findElements(By.xpath("//table[@id='viewTable']//tr[position()>1]/td[" + columnIndex + "]"));
        List<String> values = new ArrayList<>();
        for (WebElement cell : cells) {
            values.add(cell.getText().trim());
        }
        return values;
    }

    public boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public boolean isValidCGPA(String cgpaStr) {
        try {
            double cgpa = Double.parseDouble(cgpaStr);
            return cgpa >= 0 && cgpa <= 10;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean isValidMobile(String mobile) {
        return mobile.matches("\\d{10}");
    }
}


*/










