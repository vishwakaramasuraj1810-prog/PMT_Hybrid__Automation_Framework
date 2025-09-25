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

public class TaskPage extends BasePage{
    WebDriver driver;
    WebDriverWait wait;

    public TaskPage(WebDriver driver)
	{
		super(driver);
	}

    @FindBy(id = "addTask")
    WebElement addTaskBtn;

    @FindBy(id = "taskName")
    WebElement taskName;

    @FindBy(id = "dueDate")
    WebElement dueDate;

    @FindBy(id = "assignUser")
    WebElement assignUserDropdown;

    @FindBy(id = "status")
    WebElement taskStatusDropdown;

    @FindBy(id = "saveTask")
    WebElement saveTaskBtn;

    @FindBy(xpath = "//div[@id='statusMsg']")
    WebElement statusUpdatedMsg;
    
    @FindBy(id = "assignUser")
    WebElement assignUser;
    

    @FindBy(xpath = "//div[@class='error-msg']")
    WebElement errorMessage;

    @FindBy(xpath = "//table[@id='taskList']")
    WebElement taskList;

    // -------------------- Actions --------------------

    public void clickCreateTask() {
        addTaskBtn.click();
    }

    public void enterTaskDetails(String name, String desc, String user, String status) {
        taskName.clear();
        taskName.sendKeys(name);

        // Assuming dueDate auto-set or optional
        dueDate.clear();
        dueDate.sendKeys("2025-12-31");

        assignUserDropdown.sendKeys(user);
        Select statusSelect = new Select(taskStatusDropdown);
        statusSelect.selectByVisibleText(status);
    }

    public void clickSave() {
        saveTaskBtn.click();
        wait.until(ExpectedConditions.visibilityOf(statusUpdatedMsg));
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.visibilityOf(statusUpdatedMsg));
        return statusUpdatedMsg.getText();
    }
    
    public String getStatusMessage() {
        return statusUpdatedMsg.getText();
    }

    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText();
    }

    public boolean isTaskListed(String taskNameText) {
        return taskList.getText().contains(taskNameText);
    }

    public void addTask(String name, String date, String user, String status) {
        addTaskBtn.click();
        taskName.clear();
        taskName.sendKeys(name);
        dueDate.clear();
        dueDate.sendKeys(date);
        assignUser.clear();
        assignUser.sendKeys(user);
        taskStatusDropdown.sendKeys(status);
        saveTaskBtn.click();
    }
    
    public void editTask(String taskNameText, String newStatus) {
        WebElement editBtn = driver.findElement(By.xpath(
            "//table[@id='taskList']//tr[td[text()='" + taskNameText + "']]//button[contains(text(),'Edit')]"));
        editBtn.click();

        Select statusSelect = new Select(taskStatusDropdown);
        statusSelect.selectByVisibleText(newStatus);
        saveTaskBtn.click();
        wait.until(ExpectedConditions.visibilityOf(statusUpdatedMsg));
    }

    public void deleteTask(String taskNameText) {
        WebElement deleteBtn = driver.findElement(By.xpath(
            "//table[@id='taskList']//tr[td[text()='" + taskNameText + "']]//button[contains(text(),'Delete')]"));
        deleteBtn.click();
        driver.switchTo().alert().accept();
        wait.until(ExpectedConditions.invisibilityOf(deleteBtn));
    }
}
