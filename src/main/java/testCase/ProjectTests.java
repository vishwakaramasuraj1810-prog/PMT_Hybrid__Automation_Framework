package testCase;


import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.ProjectPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class ProjectTests extends BaseClass {

    ProjectPage project;

    @Test(dataProvider = "ProjectData", dataProviderClass = DataProviders.class)
    public void createProjectTest(String name, String start, String end, String desc, String user) {
        project = new ProjectPage(driver);

        project.clickCreateProject();
        project.enterProjectDetails(name, start, end, desc, user);
        project.clickSave();

        Assert.assertEquals(project.getSuccessMessage(), "Project created successfully");
        Assert.assertTrue(project.isProjectListed(name));
    }

    @Test(dataProvider = "ProjectData", dataProviderClass = DataProviders.class, dependsOnMethods = "createProjectTest")
    public void editProjectTest(String name, String start, String end, String desc, String user) {
        project = new ProjectPage(driver);

        project.editProject(name, "Updated Description");
        Assert.assertEquals(project.getSuccessMessage(), "Project updated successfully");
    }

    @Test(dataProvider = "ProjectData", dataProviderClass = DataProviders.class, dependsOnMethods = "editProjectTest")
    public void deleteProjectTest(String name, String start, String end, String desc, String user) {
        project = new ProjectPage(driver);

        project.deleteProject(name);
        Assert.assertFalse(project.isProjectListed(name));
    }
}
