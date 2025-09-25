package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProjectPage extends BasePage{

    WebDriver driver;
    WebDriverWait wait;

    public ProjectPage (WebDriver driver)
	{
		super(driver);
	}

    // -------------------- Locators --------------------
    @FindBy(id = "createProjectBtn")
    WebElement createProjectBtn;

    @FindBy(id = "projectName")
    WebElement projectNameField;

    @FindBy(id = "startDate")
    WebElement startDateField;

    @FindBy(id = "endDate")
    WebElement endDateField;

    @FindBy(id = "description")
    WebElement descriptionField;

    @FindBy(id = "assignUsers")
    WebElement assignUsersDropdown;

    @FindBy(id = "saveBtn")
    WebElement saveBtn;

    @FindBy(xpath = "//div[@class='success-msg']")
    WebElement successMessage;

    @FindBy(xpath = "//div[@class='error-msg']")
    WebElement errorMessage;

    @FindBy(xpath = "//table[@id='projectList']")
    WebElement projectList;

    // -------------------- Actions --------------------

    public void openProjectModule() {
        // Click the module button or navigate to Project page
        // Adjust if there’s a menu
        // Example: driver.findElement(By.id("projectModule")).click();
        createProjectBtn.click(); // assuming click opens creation modal
    }

    public void createProject(String name) {
        clickCreateProject();
        enterProjectDetails(name, "2025-01-01", "2025-12-31", "Auto-generated project", "User1");
        clickSave();
        wait.until(ExpectedConditions.visibilityOf(successMessage));
    }

    public void clickCreateProject() {
        createProjectBtn.click();
    }

    public void enterProjectDetails(String name, String start, String end, String desc, String user) {
        projectNameField.clear();
        projectNameField.sendKeys(name);

        startDateField.clear();
        startDateField.sendKeys(start);

        endDateField.clear();
        endDateField.sendKeys(end);

        descriptionField.clear();
        descriptionField.sendKeys(desc);

        // Handling dropdown
        Select select = new Select(assignUsersDropdown);
        select.selectByVisibleText(user);
    }

    public void clickSave() {
        saveBtn.click();
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.visibilityOf(successMessage));
        return successMessage.getText();
    }

    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText();
    }

    public boolean isProjectListed(String projectName) {
        return projectList.getText().contains(projectName);
    }

    public void editProject(String projectName, String descUpdate) {
        WebElement editBtn = driver.findElement(By.xpath(
            "//table[@id='projectList']//tr[td[text()='" + projectName + "']]//button[contains(text(),'Edit')]"));
        editBtn.click();

        descriptionField.clear();
        descriptionField.sendKeys(descUpdate);
        saveBtn.click();
        wait.until(ExpectedConditions.visibilityOf(successMessage));
    }

    public void deleteProject(String projectName) {
        WebElement deleteBtn = driver.findElement(By.xpath(
            "//table[@id='projectList']//tr[td[text()='" + projectName + "']]//button[contains(text(),'Delete')]"));
        deleteBtn.click();
        driver.switchTo().alert().accept();
        wait.until(ExpectedConditions.invisibilityOf(deleteBtn));
    }
}
