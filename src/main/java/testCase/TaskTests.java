package testCase;


import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.TaskPage;
import Pages.ProjectPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TaskTests extends BaseClass {

    ProjectPage project;
    TaskPage task;

    @Test(dataProvider = "ProjectData", dataProviderClass = DataProviders.class)
    public void setupProject(String name, String start, String end, String desc, String user) {
        project = new ProjectPage(driver);
        project.clickCreateProject();
        project.enterProjectDetails(name, start, end, desc, user);
        project.clickSave();
        Assert.assertEquals(project.getSuccessMessage(), "Project created successfully");
    }

    @Test(dataProvider = "TaskData", dataProviderClass = DataProviders.class, dependsOnMethods = "setupProject")
    public void createTaskTest(String taskName, String desc, String user, String status) {
        task = new TaskPage(driver);
        task.addTask(taskName, "2025-12-31", user, status);
        Assert.assertEquals(task.getStatusMessage(), "Task created successfully");
        Assert.assertTrue(task.isTaskListed(taskName));
    }

    @Test(dataProvider = "TaskData", dataProviderClass = DataProviders.class, dependsOnMethods = "createTaskTest")
    public void editTaskStatusTest(String taskName, String desc, String user, String status) {
        task = new TaskPage(driver);
        task.editTask(taskName, "In Progress");
        Assert.assertEquals(task.getStatusMessage(), "Task updated successfully");

        task.editTask(taskName, "Completed");
        Assert.assertEquals(task.getStatusMessage(), "Task updated successfully");
    }

    @Test(dataProvider = "TaskData", dataProviderClass = DataProviders.class, dependsOnMethods = "editTaskStatusTest")
    public void deleteTaskTest(String taskName, String desc, String user, String status) {
        task = new TaskPage(driver);
        task.deleteTask(taskName);
        Assert.assertFalse(task.isTaskListed(taskName));
    }
}
