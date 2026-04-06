package tests.testcases;

import core.models.User;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.base.BaseTest;
import tests.services.UserService;

public class UserTest extends BaseTest {

    UserService userService = new UserService();

    @Test
    public void getUserTest() {
        Response response = userService.getUser(1);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void createUserTest() {
        User user = new User();
        user.setName("Edson");
        user.setUsername("edsonQA");
        user.setEmail("edson@test.com");

        Response response = userService.createUser(user);

        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @Test
    public void updateUserTest() {
        User user = new User();
        user.setName("Updated Name");

        Response response = userService.updateUser(1, user);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void patchUserTest() {
        User user = new User();
        user.setEmail("patch@test.com");

        Response response = userService.patchUser(1, user);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void deleteUserTest() {
        Response response = userService.deleteUser(1);

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}